package com.example.standard_4asset_mcs;

import static java.lang.String.valueOf;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Environment;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import android.graphics.Color;
import java.util.Arrays;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.components.Description;

import java.util.ArrayList;
public class MainActivity extends AppCompatActivity {
    Random random = new Random();
    Button Calculate_button;
    int len = 6;
    EditText[] Date_Edit = new EditText[len+1];
    EditText[] Coupon_Edit = new EditText[len];
    EditText[] Strike_Edit = new EditText[len];
    EditText Face_value_Edit;
    EditText Risk_free_rate_Edit;
    EditText Volatility1_Edit;
    EditText Volatility2_Edit;
    EditText Volatility3_Edit;
    EditText Volatility4_Edit;
    EditText Correlation12_Edit;
    EditText Correlation13_Edit;
    EditText Correlation14_Edit;
    EditText Correlation23_Edit;
    EditText Correlation24_Edit;
    EditText Correlation34_Edit;
    EditText Knock_in_Barrier_Edit;
    EditText Dummy_Edit;
    EditText NoSimulation_Edit;
    TextView ElapsedTime_Result;
    TextView Price_Result;
    TextView Risk_rate;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle("Fast Four-asset step-down ELS Calculator");
        Date_Edit[0] = (EditText) findViewById(R.id.Basedate);
        Date_Edit[1] = (EditText) findViewById(R.id.Redemption1);
        Date_Edit[2] = (EditText) findViewById(R.id.Redemption2);
        Date_Edit[3] = (EditText) findViewById(R.id.Redemption3);
        Date_Edit[4] = (EditText) findViewById(R.id.Redemption4);
        Date_Edit[5] = (EditText) findViewById(R.id.Redemption5);
        Date_Edit[6] = (EditText) findViewById(R.id.Maturity);
        Coupon_Edit[0] = (EditText) findViewById(R.id.Coupon1);
        Coupon_Edit[1] = (EditText) findViewById(R.id.Coupon2);
        Coupon_Edit[2] = (EditText) findViewById(R.id.Coupon3);
        Coupon_Edit[3] = (EditText) findViewById(R.id.Coupon4);
        Coupon_Edit[4] = (EditText) findViewById(R.id.Coupon5);
        Coupon_Edit[5] = (EditText) findViewById(R.id.Coupon6);
        Strike_Edit[0] = (EditText) findViewById(R.id.Strike1);
        Strike_Edit[1] = (EditText) findViewById(R.id.Strike2);
        Strike_Edit[2] = (EditText) findViewById(R.id.Strike3);
        Strike_Edit[3] = (EditText) findViewById(R.id.Strike4);
        Strike_Edit[4] = (EditText) findViewById(R.id.Strike5);
        Strike_Edit[5] = (EditText) findViewById(R.id.Strike6);
        Face_value_Edit = findViewById(R.id.Face_value);
        Risk_free_rate_Edit = (EditText) findViewById(R.id.Risk_free_rate);
        Volatility1_Edit = findViewById(R.id.Volatility1);
        Volatility2_Edit = findViewById(R.id.Volatility2);
        Volatility3_Edit = findViewById(R.id.Volatility3);
        Volatility4_Edit = findViewById(R.id.Volatility4);
        Correlation12_Edit = findViewById(R.id.Correlation12);
        Correlation13_Edit = findViewById(R.id.Correlation13);
        Correlation14_Edit = findViewById(R.id.Correlation14);
        Correlation23_Edit = findViewById(R.id.Correlation23);
        Correlation24_Edit = findViewById(R.id.Correlation24);
        Correlation34_Edit = findViewById(R.id.Correlation34);
        Knock_in_Barrier_Edit = (EditText) findViewById(R.id.Knock_in_Barrier);
        Dummy_Edit = (EditText) findViewById(R.id.Dummy);
        NoSimulation_Edit = (EditText) findViewById(R.id.NoSimulation);
        ElapsedTime_Result = (TextView) findViewById(R.id.ElapsedTime);
        Risk_rate = (TextView) findViewById(R.id.Risk_rate);
        Price_Result = (TextView) findViewById(R.id.Price);
        Calculate_button = (Button) findViewById(R.id.Calculate);
        Calculate_button.setOnClickListener(new View.OnClickListener(){
            public void onClick(View argo0) {

                int  M,count=0,
                        diff_check_dayInt[]=new int[len];
                int[] check_dayInt = new int[len];
                long[] check_day = new long[len], diff_check_day=new long[len];
                double[] ddt=new double[len],
                        S1=new double[len+1],S2=new double[len+1],S3=new double[len+1],S4=new double[len+1];
                double Face_value,r,vol1,vol2,vol3,vol4, Knock_in_Barrier,dummy,
                        ran1,ran2,ran3,ran4,ran5,ran6,ran7,e1,e2,e3,e4,ran8,wb1,wb2,wb3,wb4,
                        corr12,corr13,corr23,corr14,corr24,corr34;
                double dt = 1.0 / 360.0;
                double sum = 0.0,risk=0, diff_check_day_double[]=new double[len];
                double[] coupon_rate = new double[len];
                double[] strike_price = new double[len];
                double[] indexs = new double[len];
                double[] payoff;
                double[] tot_payoff = new double[len];
                double[] disc_payoff = new double[len];
                double[] payment = new double[len];
                String[] Date = new String[len + 1];
                String[] Coupon_String = new String[len];
                String[] Strike_String = new String[len];
                String Face_value_String, Risk_free_rate_String, Knock_in_Barrier_String, Volatility1_String, Volatility2_String, Volatility3_String, Volatility4_String;
                String Correlation12_String, Correlation13_String, Correlation14_String, Correlation23_String, Correlation24_String, Correlation34_String;
                String Dummy_String, NoSimulation_String;
                for (int i = 0; i < len + 1; i++)
                {Date[i] = Date_Edit[i].getText().toString();}
                for (int i = 0; i < len; i++)
                {Coupon_String[i] = Coupon_Edit[i].getText().toString();
                    Strike_String[i] = Strike_Edit[i].getText().toString();}
                Face_value_String = Face_value_Edit.getText().toString();
                Risk_free_rate_String = Risk_free_rate_Edit.getText().toString();
                Volatility1_String = Volatility1_Edit.getText().toString();
                Volatility2_String = Volatility2_Edit.getText().toString();
                Volatility3_String = Volatility3_Edit.getText().toString();
                Volatility4_String = Volatility4_Edit.getText().toString();
                Correlation12_String = Correlation12_Edit.getText().toString();
                Correlation13_String = Correlation13_Edit.getText().toString();
                Correlation14_String = Correlation14_Edit.getText().toString();
                Correlation23_String = Correlation23_Edit.getText().toString();
                Correlation24_String = Correlation24_Edit.getText().toString();
                Correlation34_String = Correlation34_Edit.getText().toString();
                Knock_in_Barrier_String = Knock_in_Barrier_Edit.getText().toString();
                Dummy_String = Dummy_Edit.getText().toString();
                NoSimulation_String = NoSimulation_Edit.getText().toString();
                if (Date[0].trim().equals("")) {Date[0] = "20220714";}
                if (Date[1].trim().equals("")) {Date[1] = "20230110";}
                if (Date[2].trim().equals("")) {Date[2] = "20230709";}
                if (Date[3].trim().equals("")) {Date[3] = "20240105";}
                if (Date[4].trim().equals("")) {Date[4] = "20240703";}
                if (Date[5].trim().equals("")) {Date[5] = "20241230";}
                if (Date[6].trim().equals("")) {Date[6] = "20250628";}
                if (Coupon_String[0].trim().equals("")) {coupon_rate[0] = 0.05;}
                else {coupon_rate[0] = Double.parseDouble(Coupon_String[0]);}
                if (Coupon_String[1].trim().equals("")) {coupon_rate[1] = 0.1;}
                else {coupon_rate[1] = Double.parseDouble(Coupon_String[1]);}
                if (Coupon_String[2].trim().equals("")) {coupon_rate[2] = 0.15; }
                else {coupon_rate[2] = Double.parseDouble(Coupon_String[2]);}
                if (Coupon_String[3].trim().equals("")) {coupon_rate[3] = 0.2;}
                else {coupon_rate[3] = Double.parseDouble(Coupon_String[3]);}
                if (Coupon_String[4].trim().equals("")) {coupon_rate[4] = 0.25;}
                else {coupon_rate[4] = Double.parseDouble(Coupon_String[4]);}
                if (Coupon_String[5].trim().equals("")) {coupon_rate[5] = 0.3;}
                else {coupon_rate[5] = Double.parseDouble(Coupon_String[5]);}
                if (Face_value_String.trim().equals("")){Face_value = 10000.0; }
                else {Face_value = Double.parseDouble(Face_value_String);}
                if (Strike_String[0].trim().equals("")) {strike_price[0] = 85;}
                else {strike_price[0] = Double.parseDouble(Strike_String[0]);}
                if (Strike_String[1].trim().equals("")) {strike_price[1] = 80;}
                else {strike_price[1] = Double.parseDouble(Strike_String[1]);}
                if (Strike_String[2].trim().equals("")) {strike_price[2] = 75;}
                else {strike_price[2] = Double.parseDouble(Strike_String[2]);}
                if (Strike_String[3].trim().equals("")) {strike_price[3] = 70;}
                else {strike_price[3] = Double.parseDouble(Strike_String[3]);}
                if (Strike_String[4].trim().equals("")) {strike_price[4] = 65;}
                else {strike_price[4] = Double.parseDouble(Strike_String[4]);}
                if (Strike_String[5].trim().equals("")) {strike_price[5] = 60;}
                else {strike_price[5] = Double.parseDouble(Strike_String[5]);}
                if (Risk_free_rate_String.trim().equals("")) {r = 0.01;}
                else {r = Double.parseDouble(Risk_free_rate_String);}
                if (Volatility1_String.trim().equals("")) {vol1 = 0.2;}
                else {vol1 = Double.parseDouble(Volatility1_String);}
                if (Volatility2_String.trim().equals("")) {vol2 = 0.3;}
                else {vol2 = Double.parseDouble(Volatility2_String);}
                if (Volatility3_String.trim().equals("")) {vol3 = 0.25;}
                else {vol3 = Double.parseDouble(Volatility3_String);}
                if (Volatility4_String.trim().equals("")) {vol4 = 0.24;}
                else {vol4 = Double.parseDouble(Volatility4_String);}
                if (Correlation12_String.trim().equals("")) {corr12 = 0.7;}
                else {corr12 = Double.parseDouble(Correlation12_String);}
                if (Correlation13_String.trim().equals("")) {corr13 = 0.48;}
                else {corr13 = Double.parseDouble(Correlation13_String);}
                if (Correlation14_String.trim().equals("")) {corr14 = 0.27;}
                else {corr14 = Double.parseDouble(Correlation14_String);}
                if (Correlation23_String.trim().equals("")) {corr23 = 0.45;}
                else {corr23 = Double.parseDouble(Correlation23_String);}
                if (Correlation24_String.trim().equals("")) {corr24 = 0.3;}
                else {corr24 = Double.parseDouble(Correlation24_String);}
                if (Correlation34_String.trim().equals("")) {corr34 = 0.5;}
                else {corr34 = Double.parseDouble(Correlation34_String);}
                if (Knock_in_Barrier_String.trim().equals("")) {Knock_in_Barrier = 0.5 * 100.0;}
                else {Knock_in_Barrier = Double.parseDouble(Knock_in_Barrier_String) * 100.0;}
                if (Dummy_String.trim().equals("")) {dummy = 0.3; }
                else {dummy = Double.parseDouble(Dummy_String);}
                if (NoSimulation_String.trim().equals("")) {M = 1000;}
                else {M = Integer.parseInt(NoSimulation_String);}
                try {for(int i=0; i<len; i++) {
                    check_day[i]=diffOfDate(Date[0],Date[i+1]);
                    check_dayInt[i]=(int) check_day[i];}
                    for (int k=0; k<len; k++)
                    {diff_check_day[k]=diffOfDate(Date[k],Date[k+1]);
                        diff_check_dayInt[k]=(int) diff_check_day[k];
                        diff_check_day_double[k]=(double) diff_check_day[k];}}
                catch (Exception z) {z.printStackTrace();}

                double[] arr_ran1=new double[len], arr_ran2=new double[len],
                        arr_ran3=new double[len], arr_ran4=new double[len],
                        coef11=new double[len],coef12=new double[len],
                        coef21=new double[len],coef22=new double[len],
                        coef31=new double[len],coef32=new double[len],
                        coef41=new double[len],coef42=new double[len];




                for (int i=0; i<len; i++) {ddt[i]=diff_check_dayInt[i]/360.0;
                    coef11[i]=(r-0.5*Math.pow(vol1,2))*ddt[i];
                    coef12[i]=vol1*Math.sqrt(ddt[i]);
                    coef21[i]=(r-0.5*Math.pow(vol2,2))*ddt[i];
                    coef22[i]=vol2*Math.sqrt(ddt[i]);
                    coef31[i]=(r-0.5*Math.pow(vol3,2))*ddt[i];
                    coef32[i]=vol3*Math.sqrt(ddt[i]);
                    coef41[i]=(r-0.5*Math.pow(vol4,2))*ddt[i];
                    coef42[i]=vol4*Math.sqrt(ddt[i]);}
                double  coef13=(r-0.5*Math.pow(vol1,2))*dt,
                        coef14=vol1*Math.sqrt(dt),
                        coef23=(r-0.5*Math.pow(vol2,2))*dt,
                        coef24=vol2*Math.sqrt(dt),
                        coef33=(r-0.5*Math.pow(vol3,2))*dt,
                        coef34=vol3*Math.sqrt(dt),
                        coef43=(r-0.5*Math.pow(vol4,2))*dt,
                        coef44=vol4*Math.sqrt(dt);
                double[] S=new double[21];
                for (int kkk=0; kkk<21;kkk++) {
                    S[kkk]=0+kkk*10.0;
                }
                double[] sumk=new double[21],Gamma=new double[21],Delta=new double[21];
                for (int kk=0; kk<21; kk++)
                { long start = System.currentTimeMillis();
                    sum = 0.0;risk=0.0;

                    S1[0]=S[kk]; S2[0]=S[kk]; S3[0]=S[kk]; S4[0]=S[kk];

                    for (int i=0; i<len; i++)
                    {payment[i]=Face_value*(1.0 + coupon_rate[i]);}
                    for (int j=0; j<M; j++){int re_array=1;double WP=100.0;
                        for (int i=0; i<arr_ran1.length; i++){ran1=random.nextGaussian();
                            ran2=random.nextGaussian();ran3=random.nextGaussian(); ran4=random.nextGaussian();
                            arr_ran1[i] = ran1;
                            arr_ran2[i] = corr12 * ran1 + Math.sqrt( 1 - Math.pow(corr12, 2) ) * ran2;
                            arr_ran3[i] = corr13 * ran1 + ( (corr23 - corr12 * corr13) / Math.sqrt( 1 - Math.pow(corr12, 2) ) ) * ran2 + Math.sqrt( 1 -  Math.pow(corr13, 2) - Math.pow(corr23 - corr12 * corr13, 2) / (1 - Math.pow(corr12, 2))  ) * ran3;
                            arr_ran4[i] = corr14 * ran1 + ( (corr24 - corr12 * corr14) / Math.sqrt( 1 - Math.pow(corr12, 2) ) ) * ran2 + ( ( corr34 - corr13 * corr14 - (corr23 - corr12 * corr13) * (corr24 - corr12 * corr14) / (1 - Math.pow(corr12, 2)) ) / Math.sqrt(1 - Math.pow(corr13, 2) - Math.pow(corr23 - corr12 * corr13, 2) / (1 - Math.pow(corr12, 2))) ) * ran3 + Math.sqrt(1 - Math.pow(corr14,2) - Math.pow(corr24 - corr12 * corr14,2) / (1 - Math.pow(corr12, 2)) - Math.pow(corr34 - corr13 * corr14 - (corr23 - corr12 * corr13) * (corr24 - corr12 * corr14) / (1 - Math.pow(corr12, 2)), 2) / (1 - Math.pow(corr13, 2) - Math.pow(corr23 - corr12 * corr13, 2) / (1 - Math.pow(corr12, 2))) ) * ran4;
                            S1[i+1]=S1[i]*Math.exp(coef11[i]+coef12[i]*arr_ran1[i]);
                            S2[i+1]=S2[i]*Math.exp(coef21[i]+coef22[i]*arr_ran2[i]);
                            S3[i+1]=S3[i]*Math.exp(coef31[i]+coef32[i]*arr_ran3[i]);
                            S4[i+1]=S4[i]*Math.exp(coef41[i]+coef42[i]*arr_ran4[i]);
                            indexs[i] = Math.min(Math.min(S3[i+1],Math.min(S1[i+1],S2[i+1])),S4[i+1]);
                            if (indexs[i]<WP) {WP=indexs[i];}}
                        payoff=new double[len];
                        for (int n=0; n<len; n++){
                            if (indexs[n]>=strike_price[n])
                            {payoff[n]=payment[n]; re_array=0; break;}}
                        if (re_array==1){if (WP<=Knock_in_Barrier)
                        {payoff[payoff.length-1]=Face_value * indexs[indexs.length-1]/100;
                            risk +=1;}
                        else {count=count+1;
                            for (int k=0; k<len; k++){int collen=diff_check_dayInt[k]+1;
                                double[] win1=new double[collen], win2=new double[collen],
                                        win3=new double[collen], win4=new double[collen];
                                win1[0]=0.0;win2[0]=0.0;win3[0]=0.0;win4[0]=0.0;
                                wb1=Math.log(S1[k+1]/S1[k]);
                                wb2=Math.log(S2[k+1]/S2[k]);
                                wb3=Math.log(S3[k+1]/S3[k]);
                                wb4=Math.log(S4[k+1]/S4[k]);
                                for (int q=1; q<collen; q++) {
                                    ran5=random.nextGaussian();
                                    ran6=random.nextGaussian();
                                    ran7=random.nextGaussian();
                                    ran8=random.nextGaussian();
                                    e1 = coef13 + coef14 * (ran5);
                                    e2 = coef23 + coef24 * (corr12 * ran5+ Math.sqrt( 1 - Math.pow(corr12, 2) ) * ran6);
                                    e3 = coef33 + coef34 * (corr13 * ran5+ ( (corr23 - corr12 * corr13) / Math.sqrt( 1 - Math.pow(corr12, 2) ) ) * ran6 + Math.sqrt( 1 -  Math.pow(corr13, 2) - Math.pow(corr23 - corr12 * corr13, 2) / (1 - Math.pow(corr12, 2))  ) * ran7);
                                    e4 = coef43 + coef44 * (corr14 * ran5+ ( (corr24 - corr12 * corr14) / Math.sqrt( 1 - Math.pow(corr12, 2) ) ) * ran6 + ( ( corr34 - corr13 * corr14 - (corr23 - corr12 * corr13) * (corr24 - corr12 * corr14) / (1 - Math.pow(corr12, 2)) ) / Math.sqrt(1 - Math.pow(corr13, 2) - Math.pow(corr23 - corr12 * corr13, 2) / (1 - Math.pow(corr12, 2))) ) * ran7 + Math.sqrt(1 - Math.pow(corr14,2) - Math.pow(corr24 - corr12 * corr14,2) / (1 - Math.pow(corr12, 2)) - Math.pow(corr34 - corr13 * corr14 - (corr23 - corr12 * corr13) * (corr24 - corr12 * corr14) / (1 - Math.pow(corr12, 2)), 2) / (1 - Math.pow(corr13, 2) - Math.pow(corr23 - corr12 * corr13, 2) / (1 - Math.pow(corr12, 2))) ) * ran8);
                                    win1[q]=win1[q-1]+e1; win2[q]=win2[q-1]+e2;
                                    win3[q]=win3[q-1]+e3; win4[q]=win4[q-1]+e4;}
                                for (int o=0; o<collen; o++){
                                    win1[o]=o*(wb1-win1[win1.length-1])/
                                            diff_check_day_double[k]+win1[o];
                                    win2[o]=o*(wb2-win2[win2.length-1])/
                                            diff_check_day_double[k]+win2[o];
                                    win3[o]=o*(wb3-win3[win3.length-1])/
                                            diff_check_day_double[k]+win3[o];
                                    win4[o]=o*(wb4-win4[win4.length-1])/
                                            diff_check_day_double[k]+win4[o];}
                                double[][] Re_S=new double[collen][4];
                                double Re_WP=100.0;
                                for (int y=0; y<collen; y++){
                                    Re_S[y][0]=S1[k]*Math.exp(win1[y]);
                                    Re_S[y][1]=S2[k]*Math.exp(win2[y]);
                                    Re_S[y][2]=S3[k]*Math.exp(win3[y]);
                                    Re_S[y][3]=S4[k]*Math.exp(win4[y]);
                                    if (Math.min(Math.min(Re_S[y][2],Math.min(Re_S[y][0],Re_S[y][1])),Re_S[y][3])<Re_WP)
                                    {Re_WP=Math.min(Math.min(Re_S[y][2],Math.min(Re_S[y][0],Re_S[y][1])),Re_S[y][3]);}}
                                if (Re_WP<=Knock_in_Barrier)
                                {payoff[payoff.length-1]=Face_value * indexs[indexs.length-1]/100; break;}
                                else if (k==len-1)
                                {payoff[payoff.length-1]=Face_value * (1+dummy);}}}}
                        for (int k=0; k<len; k++)
                        {tot_payoff[k]=tot_payoff[k]+payoff[k];}}
                    for (int i=0; i<len; i++){
                        tot_payoff[i]=tot_payoff[i]/M;
                        disc_payoff[i]=tot_payoff[i]*Math.exp(-r*check_day[i]/360.0);
                        sum+=disc_payoff[i];}
                    long end=System.currentTimeMillis();
                    sumk[kk]=Math.round(sum*100.0)/100.0;

                    if (S1[0]==100.0) {

    ElapsedTime_Result.setText
            ("Elapsed time : \n" + (end - start) / 1000.0 + "sec");
    Price_Result.setText("Price:\n" + Math.round(sum * 100.0) / 100.0);

    Risk_rate.setText("Risk Rate : \n" + (risk / M));
    String pic_dir = Environment.getExternalStoragePublicDirectory
            (Environment.DIRECTORY_DOWNLOADS).toString();
    String filename = "4Asset_Android_Brownian_M_100.csv";
    try {
        Log.d("TEST", "CSV1");
        BufferedWriter buf = new BufferedWriter
                (new FileWriter(pic_dir + "/" + filename, true));
        buf.append(valueOf(Math.round(sum * 100.0) / 100.0));
        buf.append('\n');
        buf.close();
    } catch (FileNotFoundException f) {
        Log.d("TEST", "CSV2");
        f.printStackTrace();
    } catch (IOException g) {
        Log.d("TEST", "CSV3");
        g.printStackTrace();
    }


                }

                }
                Delta[0]=(sumk[1]-2*sumk[0]+sumk[1])/(2*10.0);
                Delta[20]=(-sumk[18]+2*sumk[19]-sumk[18])/(2*10.0);
                for (int i=1; i<20; i++){
                    Delta[i]=(sumk[i+1]-sumk[i-1])/(2*10.0);
                }
                Gamma[0]=0;Gamma[20]=0;
                for (int i=1; i<20; i++){
                    Gamma[i]=(sumk[i+1]-2*sumk[i]+sumk[i-1])/(2*10.0);
                }
                LineChart chart = findViewById(R.id.lineChart);





                ArrayList<Entry> gammaEntries = new ArrayList<>();
                ArrayList<Entry> deltaEntries = new ArrayList<>();

                for (int i = 0; i < 21; i++) {
                    gammaEntries.add(new Entry((float)S[i], (float)Gamma[i]));
                    deltaEntries.add(new Entry((float)S[i], (float)Delta[i]));
                }


                LineDataSet gammaSet = new LineDataSet(gammaEntries, "Gamma");
                gammaSet.setColor(Color.BLUE);
                gammaSet.setLineWidth(2f);

                LineDataSet deltaSet = new LineDataSet(deltaEntries, "Delta");
                deltaSet.setColor(Color.RED);
                deltaSet.setLineWidth(2f);

// 3. LineData에 두 세트 추가
                LineData lineData = new LineData();
                lineData.addDataSet(gammaSet);
                lineData.addDataSet(deltaSet);

// 4. 차트에 적용
                chart.setData(lineData);
                chart.invalidate();
                chart.post(() -> {
                    Description desc = new Description();
                    desc.setText("x");
                    desc.setTextSize(14f);
                    desc.setPosition(chart.getWidth() / 2f, chart.getHeight() - 10);
                    chart.setDescription(desc);
                });
                }});}


    public long diffOfDate(String begin, String end) throws Exception
    {SimpleDateFormat formatter=new SimpleDateFormat("yyyyMMdd");
        Date beginDate=formatter.parse(begin);
        Date endDate=formatter.parse(end);
        long diff=endDate.getTime()-beginDate.getTime();
        long diffDays=diff/(24*60*60*1000);
        return diffDays;}


}