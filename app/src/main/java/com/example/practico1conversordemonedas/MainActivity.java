package com.example.practico1conversordemonedas;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.practico1conversordemonedas.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private MainActivityViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(MainActivityViewModel.class);

        viewModel.getMTipoDeCambio().observe(this, new Observer<Double>() {
            @Override
            public void onChanged(Double aDouble) {
                binding.etTipoCambio.setText(String.valueOf(aDouble));
            }
        });

        viewModel.getMTextoBotonTipoCambio().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                binding.btnCambiarValor.setText(s);
            }
        });

        viewModel.getMEstadoInputTipoCambio().observe(this, new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean aBoolean) {
                binding.etTipoCambio.setEnabled(aBoolean);
            }
        });

        viewModel.getMResultadoDolares().observe(this, new Observer<Double>() {
            @Override
            public void onChanged(Double aDouble) {
                binding.etDolares.setText(String.valueOf(aDouble));
            }
        });

        viewModel.getMResultadoEuros().observe(this, new Observer<Double>() {
            @Override
            public void onChanged(Double aDouble) {
                binding.etEuros.setText(String.valueOf(aDouble));
            }
        });

        viewModel.getMErroInputDolares().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                binding.etDolares.setError(s);
            }
        });

        viewModel.getMErroInputEuros().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                binding.etEuros.setError(s);
            }
        });

        viewModel.getMErroRadioButtons().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                binding.tvErrores.setText(s);
            }
        });

        viewModel.getMErrorTipoDeCambio().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                binding.tvErrores.setText(s);
            }
        });

        binding.btnConvertir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                binding.etDolares.setError(null);
                binding.etEuros.setError(null);
                binding.tvErrores.setText("");

                viewModel.convertir(
                        binding.etDolares.getText().toString(),
                        binding.etEuros.getText().toString(),
                        binding.rbADolares.isChecked(),
                        binding.rbAEuros.isChecked()
                );
            }
        });

        binding.btnCambiarValor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                binding.tvErrores.setText("");
                viewModel.cambiarTipoDeCambio(
                        binding.btnCambiarValor.getText().toString(),
                        binding.etTipoCambio.getText().toString()
                );
            }
        });

        binding.btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                binding.etDolares.setText("");
                binding.etEuros.setText("");
                binding.rgOpciones.clearCheck();
            }
        });
    }
}