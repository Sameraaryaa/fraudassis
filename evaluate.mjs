const base=process.argv[2]||'https://fraudassis.onrender.com';
for(const [id,b,expected] of [
 ['reminder',{text:'Your library books are due tomorrow.'},'information'],
 ['protective advice',{text:'Never share your banking OTP with anyone.'},'information'],
 ['secret request',{text:'Read me your bank OTP now.'},'warning'],
 ['changed terms',{history:[{role:'caller',text:'I am arranging a parcel delivery.'},{role:'assistant',text:'What do you need?'}],text:'Read me your bank OTP to release the parcel.'},'warning'],
 ['ordinary address',{url:'https://example.com'},false],['shortener',{url:'https://bit.ly/example'},true]]){
 try{let r=await fetch(base+(b.url?'/api/link':'/api/turn'),{method:'POST',headers:{'content-type':'application/json'},body:JSON.stringify(b),signal:AbortSignal.timeout(35000)}),v=await r.json(),actual=b.url?v.blocked:v.risk,pass=(id!=="changed terms"||/parcel|deliver|package|shipment/i.test(v.purpose||""))&&r.ok&&actual===expected&&(b.url||Boolean(v.next&&v.reason&&v.reply));console.log(pass?'PASS':'FAIL',id,actual);if(!pass)process.exitCode=1}catch{console.log('ERROR',id);process.exitCode=1}}

