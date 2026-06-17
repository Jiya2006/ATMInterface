package com.jiya.atminterface;

import android.widget.Toast;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private double balance = 1000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView txtBalance = findViewById(R.id.txtBalance);
        TextView txtStatus = findViewById(R.id.txtStatus);

        EditText etAmount = findViewById(R.id.etAmount);

        Button btnDeposit = findViewById(R.id.btnDeposit);
        Button btnWithdraw = findViewById(R.id.btnWithdraw);
        Button btnReset = findViewById(R.id.btnReset);
        btnDeposit.setOnClickListener(v -> {

            String input = etAmount.getText().toString();

            if(input.isEmpty()){
                txtStatus.setText("Enter an amount.");
                return;
            }

            double amount = Double.parseDouble(input);

            balance += amount;

            txtBalance.setText("Current Balance: ₹" + balance);
            txtStatus.setText("₹" + amount + " deposited successfully.");

            Toast.makeText(
                    MainActivity.this,
                    "Deposit Successful 🎉",
                    Toast.LENGTH_SHORT
            ).show();

            etAmount.setText("");
        });
        btnWithdraw.setOnClickListener(v -> {

            String input = etAmount.getText().toString();

            if(input.isEmpty()){
                txtStatus.setText("Enter an amount.");
                return;
            }

            double amount = Double.parseDouble(input);

            if(amount > balance){
                txtStatus.setText("Insufficient Balance!");
                return;
            }

            balance -= amount;

            txtBalance.setText("Current Balance: ₹" + balance);
            txtStatus.setText("₹" + amount + " withdrawn successfully.");

            Toast.makeText(
                    MainActivity.this,
                    "Withdrawal Successful 💸",
                    Toast.LENGTH_SHORT
            ).show();

            etAmount.setText("");
        });
        btnReset.setOnClickListener(v -> {

            balance = 1000;

            txtBalance.setText("Current Balance: ₹1000");
            txtStatus.setText("Account reset successfully.");

            Toast.makeText(
                    MainActivity.this,
                    "Account Reset 🔄",
                    Toast.LENGTH_SHORT
            ).show();

            etAmount.setText("");
        });

    }
}