package swing.ch08;

public abstract class SmartHomeListenerAdapter implements SmartHomeListener{

    @Override
    public void onPower() {}

    @Override
    public void onPowerOff() {}

    @Override
    public void onTemperatureChange(int t) {}
}
