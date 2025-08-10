/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cryptopricetracker;
//change test
import javax.swing.*;
import java.awt.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import org.json.JSONObject;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CryptoPriceTracker extends JFrame {
    private JLabel btcLabel, ethLabel, dogeLabel, countdownLabel;
    
    public CryptoPriceTracker() {
        setTitle("Crypto Price Tracker");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1));

        btcLabel = new JLabel("Bitcoin (BTC): Loading...", JLabel.CENTER);
        ethLabel = new JLabel("Ethereum (ETH): Loading...", JLabel.CENTER);
        dogeLabel = new JLabel("Dogecoin (DOGE): Loading...", JLabel.CENTER);

        add(btcLabel);
        add(ethLabel);
        add(dogeLabel);

        updatePrices();

        // Auto-refresh every 30 seconds
        Timer timer = new Timer(30000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updatePrices();
            }
        });
        timer.start();

        setVisible(true);
        countdownLabel = new JLabel("Refreshes in 15 seconds");
        countdownLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        countdownLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(countdownLabel, BorderLayout.SOUTH);
        startCountdownTimer();
    }
    private void startCountdownTimer() {
    final int[] secondsRemaining = {15};

    Timer countdownTimer = new Timer(1000, new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            secondsRemaining[0]--;
            countdownLabel.setText("Refreshes in " + secondsRemaining[0] + " seconds");
            if (secondsRemaining[0] <= 0) {
                secondsRemaining[0] = 15;
            }
        }
    });

    countdownTimer.start();
}
    private void updatePrices() {
        try {
            String apiUrl = "https://api.coingecko.com/api/v3/simple/price?ids=bitcoin,ethereum,dogecoin&vs_currencies=usd,myr";

            HttpURLConnection connection = (HttpURLConnection) new URL(apiUrl).openConnection();
            connection.setRequestMethod("GET");

            Scanner scanner = new Scanner(connection.getInputStream());
            StringBuilder inline = new StringBuilder();

            while (scanner.hasNext()) {
                inline.append(scanner.nextLine());
            }

            scanner.close();

            JSONObject json = new JSONObject(inline.toString());

            double btcUSD = json.getJSONObject("bitcoin").getDouble("usd");
            double btcMYR = json.getJSONObject("bitcoin").getDouble("myr");

            double ethUSD = json.getJSONObject("ethereum").getDouble("usd");
            double ethMYR = json.getJSONObject("ethereum").getDouble("myr");

            double dogeUSD = json.getJSONObject("dogecoin").getDouble("usd");
            double dogeMYR = json.getJSONObject("dogecoin").getDouble("myr");

            btcLabel.setText(String.format("Bitcoin (BTC): USD %.2f | MYR %.2f", btcUSD, btcMYR));
            ethLabel.setText(String.format("Ethereum (ETH): USD %.2f | MYR %.2f", ethUSD, ethMYR));
            dogeLabel.setText(String.format("Dogecoin (DOGE): USD %.4f | MYR %.4f", dogeUSD, dogeMYR));

        } catch (Exception e) {
            btcLabel.setText("Failed to load prices.");
            ethLabel.setText("");
            dogeLabel.setText("");
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new CryptoPriceTracker();
    }
}
