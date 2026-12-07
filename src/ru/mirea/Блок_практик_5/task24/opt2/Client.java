package ru.mirea.Блок_практик_5.task24.opt2;

public class Client {
    public Chair chair;

    public void sit() {
        if (chair == null) {
            System.out.println("Стул не выбран");
        } else {
            System.out.println("Клиент сел на: " + chair);
        }
    }

    public void sit(Chair chair) {
        setChair(chair);
        sit();
    }

    public void setChair(Chair chair) {
        this.chair = chair;
    }
}
