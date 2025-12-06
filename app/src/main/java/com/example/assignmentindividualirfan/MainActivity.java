package com.example.assignmentindividualirfan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextVehiclePrice, editTextDownPayment, editTextLoanPeriod, editTextInterestRate;
    private TextView textViewLoanAmount, textViewTotalInterest, textViewTotalPayment, textViewMonthlyPayment;
    private CardView resultsCard;
    private Button buttonAbout;

    private static final DecimalFormat CURRENCY_FORMAT = new DecimalFormat("RM#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();

        Button buttonCalculate = findViewById(R.id.buttonCalculate);
        buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateLoan();
            }
        });

        Button buttonReset = findViewById(R.id.buttonReset);
        buttonReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetCalculator();
            }
        });

        // Navigation to About Page
        buttonAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                goToAboutPage();
            }
        });
    }

    private void initializeViews() {
        // Initialize Inputs
        editTextVehiclePrice = findViewById(R.id.editTextVehiclePrice);
        editTextDownPayment = findViewById(R.id.editTextDownPayment);
        editTextLoanPeriod = findViewById(R.id.editTextLoanPeriod);
        editTextInterestRate = findViewById(R.id.editTextInterestRate);

        // Initialize Outputs
        textViewLoanAmount = findViewById(R.id.textViewLoanAmount);
        textViewTotalInterest = findViewById(R.id.textViewTotalInterest);
        textViewTotalPayment = findViewById(R.id.textViewTotalPayment);
        textViewMonthlyPayment = findViewById(R.id.textViewMonthlyPayment);

        // Initialize Card and Navigation Buttons
        resultsCard = findViewById(R.id.resultsCard);
        buttonAbout = findViewById(R.id.buttonAbout);
    }

    private void calculateLoan() {
        try {
            double vehiclePrice = Double.parseDouble(editTextVehiclePrice.getText().toString());
            double downPayment = Double.parseDouble(editTextDownPayment.getText().toString());
            double loanPeriodYears = Double.parseDouble(editTextLoanPeriod.getText().toString());
            double interestRatePerYear = Double.parseDouble(editTextInterestRate.getText().toString());

            // 1. Initial Validation Checks
            if (downPayment >= vehiclePrice) {
                Toast.makeText(this, "Down payment must be less than vehicle price!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (loanPeriodYears <= 0 || interestRatePerYear <= 0) {
                Toast.makeText(this, "Loan period and interest rate must be greater than 0!", Toast.LENGTH_SHORT).show();
                return;
            }

            // 2. Calculate Loan Amount
            double loanAmount = vehiclePrice - downPayment;

            // 3. ✨ NEW: Minimum Loan Amount Check (RM15,000) ✨
            final double MIN_LOAN_AMOUNT = 15000.00;
            if (loanAmount < MIN_LOAN_AMOUNT) {
                // Display the custom error popup and stop the calculation
                Toast.makeText(this, "Loan amount must be a minimum of RM15,000.00.", Toast.LENGTH_LONG).show();
                resultsCard.setVisibility(View.GONE); // Hide results if the check fails
                return;
            }

            // 4. Final Calculations and Display
            double totalInterest = loanAmount * (interestRatePerYear / 100) * loanPeriodYears;
            double totalPayment = loanAmount + totalInterest;
            double monthlyPayment = totalPayment / (loanPeriodYears * 12);

            textViewLoanAmount.setText(CURRENCY_FORMAT.format(loanAmount));
            textViewTotalInterest.setText(CURRENCY_FORMAT.format(totalInterest));
            textViewTotalPayment.setText(CURRENCY_FORMAT.format(totalPayment));
            textViewMonthlyPayment.setText(CURRENCY_FORMAT.format(monthlyPayment));

            resultsCard.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Calculation completed!", Toast.LENGTH_SHORT).show();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please fill in all fields with valid numbers!", Toast.LENGTH_SHORT).show();
        }
    }

    private void resetCalculator() {
        editTextVehiclePrice.setText("");
        editTextDownPayment.setText("");
        editTextLoanPeriod.setText("");
        editTextInterestRate.setText("");

        textViewLoanAmount.setText("RM 0.00");
        textViewTotalInterest.setText("RM 0.00");
        textViewTotalPayment.setText("RM 0.00");
        textViewMonthlyPayment.setText("RM 0.00");

        resultsCard.setVisibility(View.GONE);
        Toast.makeText(this, "Calculator reset!", Toast.LENGTH_SHORT).show();
    }

    private void goToAboutPage() {
        Intent intent = new Intent(MainActivity.this, AboutActivity.class);
        startActivity(intent);
    }
}