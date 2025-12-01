package proxy2;

public class SmartDog implements SmartAnimalable{
    @Override
    public float getSum(float i, float j) {
        return i+j;
    }

    @Override
    public float getSub(float i, float j) {

        return i-j;
    }
}
