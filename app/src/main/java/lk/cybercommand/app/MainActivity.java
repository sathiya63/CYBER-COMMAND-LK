package lk.cybercommand.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(7,17,31), panel = Color.rgb(15,31,51), cyan = Color.rgb(0,217,245), white = Color.rgb(234,248,255), muted = Color.rgb(153,177,197);
    private LinearLayout root, content;

    @Override public void onCreate(Bundle b) { super.onCreate(b); getWindow().setStatusBarColor(bg); getWindow().setNavigationBarColor(bg); home(); }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius); d.setStroke(1, Color.rgb(30,68,91)); return d;
    }
    private TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD); return t;
    }
    private void base(String subtitle) {
        root = new LinearLayout(this); root.setOrientation(1); root.setPadding(20,22,20,18); root.setBackgroundColor(bg);
        ScrollView scroll = new ScrollView(this); scroll.setFillViewport(true);
        content = new LinearLayout(this); content.setOrientation(1); content.setPadding(0,8,0,24);
        scroll.addView(content); root.addView(scroll, new LinearLayout.LayoutParams(-1,0,1));
        TextView brand = text("◈  CYBER COMMAND LK", 21, cyan, true); root.addView(brand);
        TextView sub = text(subtitle, 12, muted, false); sub.setPadding(2,5,0,14); root.addView(sub);
        setContentView(root);
    }
    private void heading(String s) { TextView t=text(s,19,white,true); t.setPadding(0,18,0,10); content.addView(t); }
    private void para(String s) { TextView t=text(s,14,muted,false); t.setLineSpacing(5,1); t.setPadding(0,0,0,12); content.addView(t); }
    private void button(String label, Runnable action) {
        TextView b=text(label,15,white,true); b.setGravity(Gravity.CENTER_VERTICAL); b.setPadding(16,15,16,15); b.setBackground(shape(panel,18));
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.bottomMargin=10; content.addView(b,lp); b.setOnClickListener(v->action.run());
    }
    private void home() {
        base("SRI LANKA  •  LEARN  /  PROTECT  /  PREVENT");
        TextView hero=text("YOUR DIGITAL\nDEFENCE STARTS HERE.",27,white,true); hero.setLineSpacing(2,1); hero.setPadding(0,16,0,8); content.addView(hero);
        para("Learn cybersecurity safely. These tools work on your device and are designed for accounts, devices and networks you own or have permission to check.");
        heading("SECURITY TOOLKIT");
        button("◉   Password Strength Checker",()->password());
        button("⌕   Link Safety Checker",()->link());
        button("✓   Personal Security Checklist",()->checklist());
        button("⚑   Phishing Awareness Quiz",()->quiz());
        heading("LEARN CYBER SAFETY");
        para("• Use unique passwords and turn on two-step verification.\n• Never share one-time codes or recovery links.\n• Keep your phone and apps updated.\n• Check the sender and website address before signing in.\n• Only test systems when you have clear permission.");
        TextView foot=text("CYBER COMMAND LK  •  VERSION 1.0",10,muted,true); foot.setGravity(Gravity.CENTER); foot.setPadding(0,20,0,4); content.addView(foot);
    }
    private void password() {
        base("TOOLKIT  /  PASSWORD CHECK");
        heading("Password Strength Checker");
        para("Enter a sample password to check its strength locally. Do not enter a real password you currently use.");
        EditText input=new EditText(this); input.setSingleLine(true); input.setHint("Type a sample password"); input.setHintTextColor(muted); input.setTextColor(white); input.setPadding(14,12,14,12); input.setBackground(shape(panel,14)); content.addView(input);
        button("CHECK STRENGTH",()->{
            String p=input.getText().toString(); int score=0;
            if(p.length()>=12)score++; if(p.matches(".*[a-z].*")&&p.matches(".*[A-Z].*"))score++;
            if(p.matches(".*[0-9].*"))score++; if(p.matches(".*[^A-Za-z0-9].*"))score++;
            String result=p.isEmpty()?"Enter a sample first.":score<=1?"WEAK — use a longer, unique passphrase.":score<=3?"FAIR — add length and variety.":"STRONG pattern — keep it unique and enable 2-step verification.";
            para(result);
        });
        button("← BACK HOME",()->home());
    }
    private void link() {
        base("TOOLKIT  /  LINK CHECK");
        heading("Link Safety Checker");
        para("This is an offline awareness check, not a guarantee that a website is safe. It does not open or send your link anywhere.");
        EditText input=new EditText(this); input.setSingleLine(true); input.setHint("Paste a website address"); input.setHintTextColor(muted); input.setTextColor(white); input.setPadding(14,12,14,12); input.setBackground(shape(panel,14)); content.addView(input);
        button("CHECK LINK PATTERNS",()->{
            String u=input.getText().toString().trim().toLowerCase(); StringBuilder out=new StringBuilder();
            if(u.isEmpty()){para("Enter a link to check.");return;}
            if(!u.startsWith("https://"))out.append("• No HTTPS prefix detected.\n");
            if(u.contains("@")||u.contains("xn--"))out.append("• Unusual address pattern. Check the real domain carefully.\n");
            if(u.matches(".*(login|verify|wallet|urgent|claim|free-gift|password).*"))out.append("• Contains words often used in deceptive messages.\n");
            if(out.length()==0)out.append("• No simple warning pattern found. This does NOT prove the link is safe.\n");
            out.append("\nNever enter passwords or codes from unexpected messages.");
            para(out.toString());
        });
        button("← BACK HOME",()->home());
    }
    private void checklist() {
        base("LEARN  /  DEVICE SAFETY");
        heading("Personal Security Checklist");
        para("Tick these after you complete them on your own accounts and devices.");
        String[] items={"Use a different password for every important account","Enable two-step verification","Update Android and installed apps","Review account recovery email and phone","Remove apps you do not recognise","Set a screen lock on your phone","Avoid unknown public Wi-Fi for sensitive tasks","Never share OTPs or recovery codes"};
        for(String s:items){ CheckBox c=new CheckBox(this); c.setText(s); c.setTextColor(white); c.setButtonTintList(android.content.res.ColorStateList.valueOf(cyan)); c.setPadding(4,8,4,8); content.addView(c); }
        button("← BACK HOME",()->home());
    }
    private void quiz() {
        base("LEARN  /  PHISHING AWARENESS");
        heading("Quick Safety Quiz");
        para("You receive an unexpected message asking you to sign in through a shortened link. What should you do?");
        String[] opts={"Open it quickly before it expires","Do not use the link; visit the official app or site yourself","Reply with your one-time code"};
        RadioGroup group=new RadioGroup(this);
        for(String s:opts){RadioButton r=new RadioButton(this);r.setId(View.generateViewId());r.setText(s);r.setTextColor(white);r.setPadding(4,10,4,10);group.addView(r);}
        content.addView(group);
        button("SUBMIT ANSWER",()->{
            int id=group.getCheckedRadioButtonId();
            if(id==-1){para("Choose an answer first.");return;}
            RadioButton selected=findViewById(id);
            para(selected.getText().toString().startsWith("Do not")?"CORRECT! Never use unexpected sign-in links.":"Not quite. Use the official app or type the known website address yourself.");
        });
        button("← BACK HOME",()->home());
    }
}
