package ao.co.isptec.aplm.servicesimple;

import android.app.Application;

public class MyApplication extends Application {

    private int counter = 0;

    public int getCounter(){
        return counter;
    }

    public void inrementCounter(){
        counter++;
    }
}
