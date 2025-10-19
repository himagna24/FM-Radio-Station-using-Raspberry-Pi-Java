import java.io.*;

public class FMTransmitter {

    public static void main(String[] args) {
        try {
            String frequency = "100.0"; // MHz
            String audioFile = "audio_sample.wav";

            String command = "sudo ./pi_fm_rds -freq " + frequency + " -audio " + audioFile;

            System.out.println("Starting FM transmission on " + frequency + " MHz...");
            Process process = Runtime.getRuntime().exec(command);

            System.out.println("Press ENTER to stop transmission...");
            System.in.read();

            process.destroy();
            System.out.println("Transmission stopped.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
