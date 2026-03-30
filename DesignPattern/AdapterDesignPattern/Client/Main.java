package DesignPattern.AdapterDesignPattern.Client;

import DesignPattern.AdapterDesignPattern.Adaptee.WeightMachineForBabies;
import DesignPattern.AdapterDesignPattern.Adapter.WeightMachineAdapterImpl;

public class Main {

    public static void main(String[] args) {

        WeightMachineForBabies weightMachineForBabies = new WeightMachineForBabies();

        WeightMachineAdapterImpl weightMachineAdapter = new WeightMachineAdapterImpl(weightMachineForBabies);

        System.out.println("weight in Kg : " + weightMachineAdapter.getWeightInKg());
    }
}
