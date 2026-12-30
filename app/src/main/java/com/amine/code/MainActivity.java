package com.amine.code; import android.app.Activity; 
import android.os.Bundle; import android.graphics.Color; 
import android.view.Gravity; import android.widget.*; 
public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle 
    savedInstanceState) {
        super.onCreate(savedInstanceState); LinearLayout 
        layout = new LinearLayout(this); 
        layout.setOrientation(1); layout.setPadding(20, 
        30, 20, 20); layout.setGravity(Gravity.CENTER); 
        layout.setBackgroundColor(Color.rgb(15, 25, 
        40)); TextView title = new TextView(this); 
        title.setText("AMINE CODE PRO"); 
        title.setTextSize(27); 
        title.setTextColor(Color.WHITE); 
        title.setGravity(Gravity.CENTER); EditText 
        editor = new EditText(this); 
        editor.setHint("اكتب كود AMINE هنا..."); 
        editor.setTextColor(Color.WHITE); 
        editor.setHintTextColor(Color.LTGRAY); 
        editor.setGravity(Gravity.TOP); 
        editor.setMinLines(8); Button run = new 
        Button(this); run.setText("▶ تشغيل الكود"); 
        TextView result = new TextView(this); 
        result.setText("نتيجة التشغيل ستظهر هنا"); 
        result.setTextColor(Color.GREEN); 
        result.setTextSize(16); layout.addView(title); 
        layout.addView(editor); layout.addView(run); 
        layout.addView(result); run.setOnClickListener(v 
        ->
            result.setText("تم استلام الكود!\nسنضيف محرك 
            لغة AMINE قريباً.")
        ); setContentView(layout);
    }
}

