import {test,before,after} from 'node:test';
import assert from 'node:assert/strict';
process.env.NODE_ENV='test';
const {server}=await import('./server.js');
let base;
before(async()=>{await new Promise(resolve=>server.listen(0,'127.0.0.1',resolve));base='http://127.0.0.1:'+server.address().port});
after(()=>new Promise(resolve=>server.close(resolve)));
const post=(path,body)=>fetch(base+path,{method:'POST',headers:{'content-type':'application/json'},body:JSON.stringify(body)});
const check=url=>post('/api/link',{url});
for(const url of ['https://bit.ly/example','https://example.com/?redirect=elsewhere','https://example.com/file.apk']){
 test('hold with explanation and no continuation: '+url,async()=>{const v=await(await check(url)).json();assert.equal(v.blocked,true);assert.ok(v.reasons.length);assert.equal(v.continue,undefined)});
}
for(const url of ['',null,'mailto:person@example.com'])test('reject unsupported input '+url,async()=>assert.equal((await check(url)).status,400));
test('ordinary link gets one explicit continuation',async()=>{
 const url='https://example.com/books';const v=await(await check(url)).json();
 assert.equal(v.blocked,false);assert.match(v.continue,/^\/go\//);
 const open=()=>fetch(base+v.continue,{redirect:'manual'});
 const first=await open();assert.equal(first.status,303);assert.equal(first.headers.get('location'),url);assert.equal((await open()).status,410);
});
test('empty conversation receives no verdict',async()=>{const r=await post('/api/turn',{});assert.equal(r.status,400);assert.equal((await r.json()).risk,undefined)});
for(const path of ['/','/research','/directory','/assistant'])test('public page '+path,async()=>{const r=await fetch(base+path);assert.equal(r.status,200);assert.match(r.headers.get('content-type'),/text\/html/)});
