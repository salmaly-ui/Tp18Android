package com.example.viewmodellivedatademoenrichi;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class CounterViewModel extends ViewModel {

    private final MutableLiveData<Integer> compteurLiveData = new MutableLiveData<>();

    public CounterViewModel() {
        compteurLiveData.setValue(0);
    }

    public void augmenter() {
        Integer actuel = compteurLiveData.getValue();
        if (actuel != null) {
            compteurLiveData.setValue(actuel + 1);
        }
    }

    public void diminuer() {
        Integer actuel = compteurLiveData.getValue();
        if (actuel != null) {
            compteurLiveData.setValue(actuel - 1);
        }
    }

    public void remettreAZero() {
        compteurLiveData.setValue(0);
    }

    public LiveData<Integer> getCompteur() {
        return compteurLiveData;
    }
}