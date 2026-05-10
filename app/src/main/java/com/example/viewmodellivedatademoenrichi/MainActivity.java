package com.example.viewmodellivedatademoenrichi;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {

    private CounterViewModel viewModel;
    private TextView tvCount;
    private Button btnIncrement;
    private Button btnDecrement;
    private Button btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvCount = findViewById(R.id.tvCount);
        btnIncrement = findViewById(R.id.btnIncrement);
        btnDecrement = findViewById(R.id.btnDecrement);
        btnReset = findViewById(R.id.btnReset);

        viewModel = new ViewModelProvider(this).get(CounterViewModel.class);

        viewModel.getCompteur().observe(this, nouvelleValeur -> {
            tvCount.setText(String.valueOf(nouvelleValeur));
        });

        btnIncrement.setOnClickListener(v -> viewModel.augmenter());
        btnDecrement.setOnClickListener(v -> viewModel.diminuer());
        btnReset.setOnClickListener(v -> viewModel.remettreAZero());
    }
}