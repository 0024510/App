package kr.ac.kopo.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    private TextView tvResultUser, tvResultDetail, tvAchievement;
    private Button btnMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // 💡 위의 XML 파일에 선언한 ID들과 한 글자도 틀리지 않게 꽁꽁 묶어줍니다.
        tvResultUser = findViewById(R.id.tvResultUser);
        tvResultDetail = findViewById(R.id.tvResultDetail);
        tvAchievement = findViewById(R.id.tvAchievement);
        btnMain = findViewById(R.id.btnMain);

        // 데이터 수신
        Intent intent = getIntent();
        String name = intent.getStringExtra("USER_NAME");
        int targetTimeMinutes = intent.getIntExtra("TARGET_TIME", 1);
        int elapsedSeconds = intent.getIntExtra("ACTUAL_SECONDS", 0);

        // 연산을 위해 단위를 '초'로 통일하여 달성률 계산
        int targetSeconds = targetTimeMinutes * 60;
        double achievementRate = 0.0;
        if (targetSeconds > 0) {
            achievementRate = ((double) elapsedSeconds / targetSeconds) * 100;
        }

        // 최대 달성률은 100%를 넘지 않도록 제한
        if (achievementRate > 100.0) {
            achievementRate = 100.0;
        }

        // 소수점 첫째자리까지만 표현하기 위해 포맷팅
        String finalRate = String.format(java.util.Locale.KOREA, "%.1f", achievementRate);

        // UI 데이터 세팅
        if (name == null || name.isEmpty()) {
            name = "사용자";
        }
        tvResultUser.setText(name + " 님 수고하셨습니다!");
        tvResultDetail.setText("목표 " + targetTimeMinutes + "분 중 " + elapsedSeconds + "초 집중 성공");
        tvAchievement.setText("최종 달성률: " + finalRate + "%");

        // 메인 화면으로 돌아가기 기능
        btnMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent mainIntent = new Intent(ResultActivity.this, MainActivity.class);
                mainIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(mainIntent);
                finish();
            }
        });
    }
}