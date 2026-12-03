package com.pediaanesth.calculator;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.text.InputType;
import java.util.Locale;

public class MainActivity extends Activity {
    int navy = Color.rgb(18, 39, 60);
    EditText ageInput, actualWeight, hbStart, hbTarget;
    Spinner unitSpinner;
    TextView output;
    LinearLayout root;

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.rgb(18, 39, 60));
        getWindow().setNavigationBarColor(Color.rgb(18, 39, 60));
        buildUi();
    }
    int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density); }
    TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(null, Typeface.BOLD); return t;
    }
    EditText field(String hint, boolean decimal) {
        EditText e = new EditText(this); e.setSingleLine(true); e.setTextSize(16);
        e.setHint(hint); e.setPadding(dp(12), dp(8), dp(12), dp(8));
        e.setInputType(decimal ? (InputType.TYPE_CLASS_NUMBER|InputType.TYPE_NUMBER_FLAG_DECIMAL) : InputType.TYPE_CLASS_NUMBER);
        e.setBackgroundColor(Color.rgb(245,248,250)); return e;
    }
    void space(int h) { View v = new View(this); root.addView(v, new LinearLayout.LayoutParams(1,dp(h))); }
    void label(String s) { TextView t=text(s,14,Color.rgb(55,70,85),true); root.addView(t); space(4); }
    void buildUi() {
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20),dp(18),dp(20),dp(24)); root.setBackgroundColor(Color.WHITE);
        scroll.addView(root); setContentView(scroll);

        TextView title=text("PediaAnesth",28,Color.rgb(18,39,60),true); root.addView(title);
        TextView sub=text("Pediatric Weight & Blood Volume Calculator",13,Color.rgb(20,145,145),true); root.addView(sub);
        space(18);
        label("USIA PASIEN");
        LinearLayout ageRow=new LinearLayout(this); ageRow.setOrientation(LinearLayout.HORIZONTAL);
        ageInput=field("Masukkan usia",false);
        ageRow.addView(ageInput,new LinearLayout.LayoutParams(0,dp(52),1));
        unitSpinner=new Spinner(this);
        String[] units={"Hari","Bulan","Tahun"};
        unitSpinner.setAdapter(new ArrayAdapter<String>(this,android.R.layout.simple_spinner_dropdown_item,units));
        ageRow.addView(unitSpinner,new LinearLayout.LayoutParams(dp(112),dp(52)));
        root.addView(ageRow);
        space(12);
        label("BERAT BADAN AKTUAL (kg), JIKA ADA");
        actualWeight=field("Kosongkan untuk estimasi usia",true); root.addView(actualWeight,new LinearLayout.LayoutParams(-1,dp(52)));
        space(12);
        label("Hb AWAL (g/dL), OPSIONAL");
        hbStart=field("Contoh: 12",true); root.addView(hbStart,new LinearLayout.LayoutParams(-1,dp(52)));
        space(12);
        label("TARGET Hb (g/dL), OPSIONAL");
        hbTarget=field("Contoh: 8",true); root.addView(hbTarget,new LinearLayout.LayoutParams(-1,dp(52)));
        space(18);
        Button calc=new Button(this); calc.setText("HITUNG"); calc.setTextColor(Color.WHITE);
        calc.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(20,145,145)));
        root.addView(calc,new LinearLayout.LayoutParams(-1,dp(54)));
        space(18);
        output=text("Hasil perhitungan akan tampil di sini.",16,Color.rgb(18,39,60),false);
        output.setPadding(dp(14),dp(14),dp(14),dp(14)); output.setBackgroundColor(Color.rgb(240,247,248));
        root.addView(output);
        space(16);
        TextView note=text("CATATAN KESELAMATAN\nEstimasi berat berdasarkan usia bukan pengganti penimbangan. Untuk dosis obat, transfusi, dan keputusan klinis, utamakan berat badan aktual dan protokol setempat. Usia 13–16 tahun tidak memiliki rumus estimasi usia tunggal yang cukup andal di aplikasi ini, sehingga berat aktual perlu dimasukkan. Nilai EBV adalah perkiraan dan harus disesuaikan dengan kondisi pasien.",12,Color.rgb(90,100,110),false);
        root.addView(note);
        calc.setOnClickListener(v -> calculate());
    }

    double parse(EditText e) { try { return Double.parseDouble(e.getText().toString().trim().replace(",",".")); } catch(Exception ex) { return Double.NaN; } }
    String fmt(double d) { return String.format(Locale.getDefault(),"%.1f",d); }

    void calculate() {
        double age=parse(ageInput);
        if (Double.isNaN(age) || age < 0) { ageInput.setError("Masukkan usia yang valid"); return; }
        String unit=unitSpinner.getSelectedItem().toString();
        double days = unit.equals("Hari") ? age : unit.equals("Bulan") ? age*30.4375 : age*365.25;
        if (days < 1 || days > 16*365.25) { ageInput.setError("Rentang usia 1 hari sampai 16 tahun"); return; }

        double months=days/30.4375, years=days/365.25;
        double measured=parse(actualWeight);
        boolean hasMeasured=!Double.isNaN(measured) && measured>0;
        double kg=Double.NaN; String weightMethod="";
        if (hasMeasured) { kg=measured; weightMethod="Berat aktual yang dimasukkan"; }
        else if (days < 30.4375) { kg=3.5; weightMethod="Patokan neonatus 3,5 kg (perkiraan kasar)"; }
        else if (months < 12) { kg=0.5*months+4; weightMethod="APLS: 0,5 × usia (bulan) + 4"; }
        else if (years <= 5) { kg=2*Math.floor(years)+8; weightMethod="APLS: 2 × usia (tahun) + 8"; }
        else if (years <= 12) { kg=3*Math.floor(years)+7; weightMethod="Luscombe & Owens: 3 × usia (tahun) + 7"; }
        else {
            output.setText("Usia " + fmt(years) + " tahun.\n\nUntuk usia di atas 12 sampai 16 tahun, masukkan BERAT BADAN AKTUAL. Estimasi berdasarkan usia saja tidak cukup andal untuk digunakan sebagai dasar perhitungan klinis.");
            actualWeight.setError("Berat aktual diperlukan untuk usia >12 tahun"); return;
        }

        double mlkg = days < 28 ? 90 : months < 12 ? 80 : years <= 12 ? 75 : 70;
        double ebv=kg*mlkg;
        StringBuilder result=new StringBuilder();
        result.append("HASIL PERHITUNGAN\n\n");
        result.append("Usia: ").append(fmt(days)).append(" hari (").append(fmt(years)).append(" tahun)\n");
        result.append("Berat badan: ").append(fmt(kg)).append(" kg\n");
        result.append("Dasar berat: ").append(weightMethod).append("\n\n");
        result.append("EBV: ").append((int)Math.round(mlkg)).append(" mL/kg\n");
        result.append("Estimasi volume darah: ").append((int)Math.round(ebv)).append(" mL\n\n");
        result.append("Perkiraan kehilangan darah:\n");
        result.append("10% EBV: ").append((int)Math.round(ebv*.10)).append(" mL\n");
        result.append("15% EBV: ").append((int)Math.round(ebv*.15)).append(" mL\n");
        result.append("20% EBV: ").append((int)Math.round(ebv*.20)).append(" mL\n");

        double h1=parse(hbStart), h2=parse(hbTarget);
        if (!Double.isNaN(h1) && !Double.isNaN(h2) && h1>0 && h2>=0 && h2<h1) {
            double mabl=ebv*(h1-h2)/h1;
            result.append("\nMABL (rumus sederhana): ").append((int)Math.round(mabl)).append(" mL\n");
            result.append("Rumus: EBV × (Hb awal − Hb target) / Hb awal\n");
        } else if (!Double.isNaN(h1) || !Double.isNaN(h2)) {
            result.append("\nMABL tidak dihitung: periksa Hb awal dan target (target harus lebih rendah dari Hb awal).\n");
        }
        result.append("\nCatatan: EBV default ").append((int)mlkg).append(" mL/kg adalah nilai perkiraan menurut kelompok usia. Hasil bukan instruksi transfusi atau batas aman perdarahan.");
        output.setText(result.toString());
    }
}
