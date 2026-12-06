package tv.stremio.smarttube;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final String BETA="org.smarttube.beta", STABLE="org.smarttube.stable", PREF="preferred";
    @Override public void onCreate(Bundle b){super.onCreate(b);showHome("Pronto para encaminhar links do YouTube para o SmartTube.");route(getIntent());}
    @Override protected void onNewIntent(Intent i){super.onNewIntent(i);setIntent(i);route(i);}
    private void route(Intent i){if(i==null)return;String raw=i.getDataString();if(raw==null)raw=i.getStringExtra(Intent.EXTRA_TEXT);if(raw==null)return;
        UriRouter.Route r=UriRouter.parse(raw);if(r==null){showHome("Link não suportado. Apenas URLs públicas do YouTube são aceites.");return;}
        String p=getPreferences(MODE_PRIVATE).getString(PREF,BETA), f=BETA.equals(p)?STABLE:BETA;
        if(!launch(p,r.targetUrl)&&!launch(f,r.targetUrl))showHome("SmartTube Stable/Beta não encontrado. Instale uma variante através do projeto oficial.");
    }
    private boolean launch(String pkg,String url){try{Intent x=new Intent(Intent.ACTION_VIEW,Uri.parse(url));x.setPackage(pkg);x.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);startActivity(x);return true;}catch(ActivityNotFoundException|SecurityException e){return false;}}
    private void showHome(String msg){LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setGravity(Gravity.CENTER);root.setPadding(40,30,40,30);root.setBackgroundColor(Color.rgb(16,22,30));TextView t=new TextView(this);t.setText("Stremio SmartTube TV\n\n"+msg);t.setTextColor(Color.WHITE);t.setTextSize(20);t.setGravity(Gravity.CENTER);root.addView(t);Button b=button("Preferir SmartTube Beta",BETA);root.addView(b);Button s=button("Preferir SmartTube Stable",STABLE);root.addView(s);Button o=new Button(this);o.setText("Projeto oficial SmartTube");o.setOnClickListener(v->startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("https://github.com/yuliskov/SmartTube"))));root.addView(o);setContentView(root);b.requestFocus();}
    private Button button(String label,String pkg){Button b=new Button(this);b.setText(label);b.setOnClickListener(v->{getPreferences(MODE_PRIVATE).edit().putString(PREF,pkg).apply();showHome("Preferência guardada.");});return b;}
}
