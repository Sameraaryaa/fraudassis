package in.fraudshield.mobile;
import android.app.*;
import android.content.*;
import android.os.Bundle;
import android.service.notification.*;
import java.util.Locale;
public class NoticeService extends NotificationListenerService {
 public void onNotificationPosted(StatusBarNotification event){
  if(event.getPackageName().equals(getPackageName()))return;
  Bundle b=event.getNotification().extras;
  if(b==null)return;
  String s=(b.getCharSequence(Notification.EXTRA_TITLE,"")+" "+b.getCharSequence(Notification.EXTRA_BIG_TEXT,b.getCharSequence(Notification.EXTRA_TEXT,""))).toLowerCase(Locale.ROOT);
  if(s.matches("(?s).*(never|do not|don't) (share|send|tell|read).*"))return;
  String reason=null;
  if(s.matches("(?s).*(share|read|send|tell|give).{0,32}(otp|one.time password|banking code|upi pin).*"))reason="Someone may be asking for a banking code.";
  else if(s.contains("digital arrest")||s.contains("safe verification account"))reason="This notification may contain an impersonation demand.";
  if(reason==null)return;
  String key=event.getKey()+":"+reason;
  if(key.equals(getSharedPreferences("shield",0).getString("lastNotice","")))return;
  getSharedPreferences("shield",0).edit().putString("lastNotice",key).apply();
  ShieldActivity.save(this,"Notification warning",reason+" Source app: "+event.getPackageName());
  NotificationManager manager=getSystemService(NotificationManager.class);
  manager.createNotificationChannel(new NotificationChannel("warnings","Scam warnings",NotificationManager.IMPORTANCE_HIGH));
  PendingIntent view=PendingIntent.getActivity(this,0,new Intent(this,ShieldActivity.class).putExtra("reports",true),PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT);
  manager.notify(event.getKey().hashCode(),new Notification.Builder(this,"warnings").setSmallIcon(android.R.drawable.ic_dialog_alert).setContentTitle("Check this request").setContentText(reason).setContentIntent(view).setAutoCancel(true).build());
 }
}
