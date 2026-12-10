
package plant;

import javax.swing.*;
import java.awt.*;

public class PlantDashboard extends JFrame {

	// Plant statistics
	private JLabel heightLabel;
	private JLabel growthRateLabel;

	// Water controls
	private JSlider waterSlider;
	private JComboBox<String> waterFrequency;

	// Light controls
	private JSlider frequencySlider;
	private JSlider hoursSlider;

	public PlantDashboard() {

		setTitle("Growing a Plant Model");
		setSize(850, 550);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

		JLabel title = new JLabel("Growing a Plant Model", SwingConstants.CENTER);

		title.setFont(new Font("Arial", Font.BOLD, 26));

		mainPanel.add(title, BorderLayout.NORTH);

		JPanel centerPanel = new JPanel(new GridLayout(1, 3, 10, 10));

		// WATER SETTINGS

		JPanel waterPanel = new JPanel();

		waterPanel.setLayout(new BoxLayout(waterPanel, BoxLayout.Y_AXIS));

		waterPanel.setBorder(BorderFactory.createTitledBorder("Water Settings"));

		JLabel waterAmountLabel = new JLabel("Water Amount (ml):");

		waterSlider = new JSlider(0, 1000, 500);

		waterSlider.setMajorTickSpacing(250);
		waterSlider.setPaintTicks(true);
		waterSlider.setPaintLabels(true);

		JLabel waterFrequencyLabel = new JLabel("Water Frequency:");

		String[] waterOptions = { "Every Day", "Every 2 Days", "Every 3 Days", "Every 4 Days", "Every 5 Days",
				"Every 6 Days", "Every Week" };

		waterFrequency = new JComboBox<>(waterOptions);

		waterPanel.add(waterAmountLabel);
		waterPanel.add(waterSlider);
		waterPanel.add(Box.createVerticalStrut(25));

		waterPanel.add(waterFrequencyLabel);
		waterPanel.add(waterFrequency);
		waterPanel.add(Box.createVerticalStrut(30));

		// LIGHT SETTINGS

		JPanel lightPanel = new JPanel();

		lightPanel.setLayout(new BoxLayout(lightPanel, BoxLayout.Y_AXIS));

		lightPanel.setBorder(BorderFactory.createTitledBorder("Light Settings"));

		JLabel frequencyLabel = new JLabel("Light Frequency (nm):");

		frequencySlider = new JSlider(400, 700, 550);

		frequencySlider.setMajorTickSpacing(100);
		frequencySlider.setPaintTicks(true);
		frequencySlider.setPaintLabels(true);

		JLabel hoursLabel = new JLabel("Light Hours:");

		hoursSlider = new JSlider(0, 24, 1);

		hoursSlider.setMajorTickSpacing(2);
		hoursSlider.setPaintTicks(true);
		hoursSlider.setPaintLabels(true);

		lightPanel.add(frequencyLabel);
		lightPanel.add(frequencySlider);
		lightPanel.add(Box.createVerticalStrut(20));

		lightPanel.add(hoursLabel);
		lightPanel.add(hoursSlider);

		// PLANT STATISTICS

		JPanel statsPanel = new JPanel();

		statsPanel.setLayout(new BoxLayout(statsPanel, BoxLayout.Y_AXIS));

		statsPanel.setBorder(BorderFactory.createTitledBorder("Plant Statistics"));

		JLabel heightTitle = new JLabel("Height:");

		heightLabel = new JLabel("0 cm");

		heightLabel.setFont(new Font("Arial", Font.BOLD, 22));

		JLabel growthTitle = new JLabel("Growth Rate:");

		growthRateLabel = new JLabel("0 cm/day");

		growthRateLabel.setFont(new Font("Arial", Font.BOLD, 22));

		JButton refreshButton = new JButton("Calculate");

		
		
		
		refreshButton.addActionListener(e -> {

			int waterAmount = waterSlider.getValue();

			int lightFrequency = frequencySlider.getValue();

			int lightHours = hoursSlider.getValue();

			String wateringSchedule = (String) waterFrequency.getSelectedItem();

			int waterSoil = 0;
			int waterMol = waterAmount * 18;
			double growRate = 0.035;
			double plantHeight = 0;
			int growTime = 49;
			int atp = 0;
			int nadph = 0;
			

			for (int d = 0; d < growTime; d++) {
				switch (wateringSchedule) {
				case "Every Day":
					waterSoil += waterMol;
					break;
				case "Every 2 Days":
					waterSoil += (double) waterMol / 2;
					break;
				case "Every 3 Days":
					waterSoil += (double) waterMol / 3;
					break;
				case "Every 4 Days":
					waterSoil += (double) waterMol / 4;
					break;
				case "Every 5 Days":
					waterSoil += (double) waterMol / 5;
					break;
				case "Every 6 Days":
					waterSoil += (double) waterMol / 6;
					break;
				case "Every Week":
					waterSoil += (double) waterMol / 7;
					break;
				}
				for (int h = 0; h < lightHours; h++) {
					if (lightFrequency >= 400 && lightFrequency <= 500) {
						atp += 18;
						nadph += 12;
						waterSoil -= 12;
					} else if (lightFrequency >= 500 && lightFrequency <= 600) {
						
						atp += 3;
						nadph += 2;
						waterSoil -= 2;

					}else {
						atp += 12;
						nadph += 8;
						waterSoil -= 8;
					}
				}
				for (int h = 0; h < (24); h++) {
					if (waterSoil >= 12 && atp >= 18 && nadph >= 12) {
						plantHeight += growRate;
						waterSoil -= 12;
						atp -= 18;
						nadph -= 12;
					}
				}
					
					
				
			}

			heightLabel.setText(plantHeight + " cm");

			if(plantHeight > 0) {
				growthRateLabel.setText((plantHeight / growTime) + " cm/day");
			}else {
				growthRateLabel.setText("0 cm/day");
			}
			

		});

		statsPanel.add(heightTitle);
		statsPanel.add(heightLabel);

		statsPanel.add(Box.createVerticalStrut(25));

		statsPanel.add(growthTitle);
		statsPanel.add(growthRateLabel);

		statsPanel.add(Box.createVerticalStrut(40));

		statsPanel.add(refreshButton);

		// ADD PANELS

		centerPanel.add(waterPanel);
		centerPanel.add(lightPanel);
		centerPanel.add(statsPanel);

		mainPanel.add(centerPanel, BorderLayout.CENTER);

		add(mainPanel);
	}

	public int getWaterAmount() {
		return waterSlider.getValue();
	}

	public String getWaterFrequency() {
		return (String) waterFrequency.getSelectedItem();
	}

	public int getLightFrequency() {
		return frequencySlider.getValue();
	}

	public int getLightHours() {
		return hoursSlider.getValue();
	}

	public static void main(String[] args) {

		SwingUtilities.invokeLater(() -> {

			PlantDashboard dashboard = new PlantDashboard();

			dashboard.setVisible(true);

		});
	}
}
