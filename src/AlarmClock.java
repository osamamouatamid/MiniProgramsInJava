import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.util.Scanner;
import java.util.TreeMap;

public class AlarmClock implements Runnable{

    private final LocalTime alarmTime;
    private final String filePath;
    private final Scanner scanner;
    AlarmClock(LocalTime alarmTime, String filePath, Scanner scanner){
        this.alarmTime = alarmTime;
        this.filePath = filePath;
        this.scanner = scanner;
    }
    @Override
    public void run() {

        while (LocalTime.now().isBefore(alarmTime)) {
            try {
                Thread.sleep(1000);

                int hour = LocalTime.now().getHour();
                int min = LocalTime.now().getMinute();
                int sec = LocalTime.now().getSecond();

                System.out.printf("\r%02d:%02d:%02d", hour, min, sec);

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
        }
        }
        playSound(filePath);
    }
    private void playSound( String filePath){
        File audiofile = new File(filePath);

        try(AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(audiofile)){
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
            System.out.println("\n press enter to stop alarm! ");
            scanner.nextLine();
            clip.stop();
            scanner.close();

        }
        catch (UnsupportedAudioFileException e){
            System.out.println("audio file not supported");
        }
        catch (LineUnavailableException e){
            System.out.println("audio is unavailable ");
        }
        catch (IOException e){
            System.out.println("Error");
        }
    }


}
