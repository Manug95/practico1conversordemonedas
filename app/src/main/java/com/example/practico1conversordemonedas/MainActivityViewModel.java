package com.example.practico1conversordemonedas;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

public class MainActivityViewModel extends AndroidViewModel {
    private double tipoDeCambio = 0.87;
    private MutableLiveData<String> mTextoBotonTipoCambio;
    private MutableLiveData<Boolean> mEstadoInputTipoCambio;
    private MutableLiveData<Double> mTipoDeCambio;
    private MutableLiveData<Double> mResultadoDolares;
    private MutableLiveData<Double> mResultadoEuros;
    private MutableLiveData<String> mErrorRadioButtons;
    private MutableLiveData<String> mErrorInputDolares;
    private MutableLiveData<String> mErrorInputEuros;
    private MutableLiveData<String> mErrorTipoDeCambio;

    public MainActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<String> getMTextoBotonTipoCambio() {
        if (mTextoBotonTipoCambio == null) {
            mTextoBotonTipoCambio = new MutableLiveData<>();
        }
        return mTextoBotonTipoCambio;
    }

    public LiveData<Boolean> getMEstadoInputTipoCambio() {
        if (mEstadoInputTipoCambio == null) {
            mEstadoInputTipoCambio = new MutableLiveData<>();
        }
        return mEstadoInputTipoCambio;
    }

    public LiveData<Double> getMTipoDeCambio() {
        if (mTipoDeCambio == null) {
            mTipoDeCambio = new MutableLiveData<>();
            mTipoDeCambio.setValue(tipoDeCambio);
        }
        return mTipoDeCambio;
    }

    public LiveData<Double> getMResultadoDolares() {
        if (mResultadoDolares == null) {
            mResultadoDolares = new MutableLiveData<>();
        }
        return mResultadoDolares;
    }

    public LiveData<Double> getMResultadoEuros() {
        if (mResultadoEuros == null) {
            mResultadoEuros = new MutableLiveData<>();
        }
        return mResultadoEuros;
    }

    public LiveData<String> getMErroRadioButtons() {
        if (mErrorRadioButtons == null) {
            mErrorRadioButtons = new MutableLiveData<>();
        }
        return mErrorRadioButtons;
    }

    public LiveData<String> getMErroInputDolares() {
        if (mErrorInputDolares == null) {
            mErrorInputDolares = new MutableLiveData<>();
        }
        return mErrorInputDolares;
    }

    public LiveData<String> getMErroInputEuros() {
        if (mErrorInputEuros == null) {
            mErrorInputEuros = new MutableLiveData<>();
        }
        return mErrorInputEuros;
    }

    public LiveData<String> getMErrorTipoDeCambio() {
        if (mErrorTipoDeCambio == null) {
            mErrorTipoDeCambio = new MutableLiveData<>();
        }
        return mErrorTipoDeCambio;
    }

    public void cambiarTipoDeCambio(String btnText, String nuevoTipoCambio) {
        if (btnText.equals("Cambiar Valor")) {
            mEstadoInputTipoCambio.setValue(true);
            mTextoBotonTipoCambio.setValue("Confirmar");
        } else {
            try {
                tipoDeCambio = Double.parseDouble(nuevoTipoCambio);
                if (tipoDeCambio < 0) {
                    mErrorTipoDeCambio.setValue("Ingrese un valor positivo");
                    return;
                }

                mErrorTipoDeCambio.setValue("");
                mTipoDeCambio.setValue(tipoDeCambio);
                mTextoBotonTipoCambio.setValue("Cambiar Valor");
                mEstadoInputTipoCambio.setValue(false);
            } catch (NumberFormatException e) {
                mErrorTipoDeCambio.setValue("Ingrese un valor válido");
            }
        }
    }

    public void convertir(String dolaresStr, String eurosStr, boolean aDolares, boolean aEuros) {
        if (!aDolares && !aEuros){
            mErrorRadioButtons.setValue("Seleccione una opción");
            return;
        }
        if (dolaresStr.isEmpty() && eurosStr.isEmpty()) {
            mErrorInputDolares.setValue("Ingrese un valor");
            mErrorInputEuros.setValue("Ingrese un valor");
            return;
        }

        if (aDolares)
            convertirADolares(eurosStr);
        else
            convertirAEuros(dolaresStr);
    }

    private void convertirADolares(String eurosStr) {
        if (eurosStr.isEmpty()) {
            mErrorInputEuros.setValue("Ingrese un valor");
            return;
        }
        try {
            double euros = Double.parseDouble(eurosStr);
            if (euros < 0) {
                mErrorInputEuros.setValue("Ingrese un valor positivo");
                return;
            }
            mResultadoDolares.setValue(redondear(euros / tipoDeCambio));
        } catch (NumberFormatException e) {
            mErrorInputDolares.setValue("Ingrese un valor válido");
        }
    }

    private void convertirAEuros(String dolaresStr) {
        if (dolaresStr.isEmpty()) {
            mErrorInputDolares.setValue("Ingrese un valor");
            return;
        }
        try {
            double dolares = Double.parseDouble(dolaresStr);
            if (dolares < 0) {
                mErrorInputDolares.setValue("Ingrese un valor positivo");
                return;
            }
            mResultadoEuros.setValue(redondear(dolares * tipoDeCambio));
        } catch (NumberFormatException e) {
            mErrorInputEuros.setValue("Ingrese un valor válido");
        }
    }

    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
