package kr.ac.kopo.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.Button;
import android.widget.Chronometer;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TimerActivity extends AppCompatActivity {

    private TextView tvWelcome, tvTargetInfo;
    private Chronometer chronometer;
    private Button btnStop;
    private String userName;
    private int targetTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timer);

        // 💡 XML 파일의 ID들과 완벽하게 한 토막도 틀리지 않고 매칭시킵니다.
        tvWelcome = findViewById(R.id.tvWelcome);
        tvTargetInfo = findViewById(R.id.tvTargetInfo);
        chronometer = findViewById(R.id.chronometer);
        btnStop = findViewById(R.id.btnStop);

        Intent intent = getIntent();
        if (intent != null) {
            userName = intent.getStringExtra("USER_NAME");
            targetTime = intent.getIntExtra("TARGET_TIME", 0);
        }

        if (userName == null) {
            userName = "사용자";
        }

        tvWelcome.setText(userName + "님, 집중을 시작하세요!");
        tvTargetInfo.setText("목표 시간: " + targetTime + "분");

        chronometer.setBase(SystemClock.elapsedRealtime());
        chronometer.start();

        btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chronometer.stop();

                long elapsedMillis = SystemClock.elapsedRealtime() - chronometer.getBase();
                int actualSeconds = (int) (elapsedMillis / 1000);

                Intent resultIntent = new Intent(TimerActivity.this, ResultActivity.class);
                resultIntent.putExtra("USER_NAME", userName);
                resultIntent.putExtra("TARGET_TIME", targetTime);
                resultIntent.putExtra("ACTUAL_SECONDS", actualSeconds);
                startActivity(resultIntent);
                finish();
            }
        });
    }
}