package ucu.edu.ua.apps.task3;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class ProxyImage implements MyImage {
    private String filename;

    @Override
    public void display() {
        MyImage img = new RealImage(filename);
        img.display();
    }


}
