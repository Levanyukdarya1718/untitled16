import javax.management.StringValueExp;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

//    JButton generateButton = new JButton("Генерировать");
//    JFrame frame = new JFrame("Генератор случайных чисел");
//    JLabel numberLabel = new JLabel("Нажать");
//    generateButton.addActionListener(new ActionListener() {
//        @Override
//        public void actionPerformed(ActionEvent e) {
//            Random random = new Random();
//            int randomNumber = random.nextInt(100) + 1;
//            // Отображение числа в метке
//            numberLabel.setText(String.valueOf(randomNumber));
//        }
//    });
//    frame.setLayout(new FlowLayout());
//    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//    frame.setSize(300, 150);
//    frame.add(generateButton);
//    frame.add(numberLabel);
//    frame.setVisible(true);


    JFrame frame = new JFrame("Лист регистрации");
    JLabel nameLabel = new JLabel("Имя: ");
    JTextField nameField = new JTextField(10);
    JLabel ageLabel = new JLabel("Возраст: ");
    JTextField ageField = new JTextField(10);

    JButton submitButton = new JButton("Нажать");
    JLabel  resultLabel = new JLabel("");

    submitButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String name = nameField.getText().trim();
            String ageText = ageField.getText().trim();
            if (name.isEmpty()) {
                resultLabel.setText("Ошибка: имя не может быть пустым");
                resultLabel.setForeground(Color.RED);
                return;
            }
            if (ageText.isEmpty()) {
                resultLabel.setText("Ошибка: возраст не может быть пустым");
                resultLabel.setForeground(Color.RED);
                return;
            }
            int age = -1;
            try {
                age = Integer.parseInt(ageText);
            } catch (NumberFormatException ex) {
                resultLabel.setText("Ошибка: возраст должен быть числом");
                resultLabel.setForeground(Color.RED);
                return;
            }
            if (age < 0) {
                resultLabel.setText("Ошибка: возраст не может быть отрицательным");
                resultLabel.setForeground(Color.RED);
                return;
            }
            resultLabel.setText("Пользователь: " + name + ", возраст: " + age);
            resultLabel.setForeground(Color.BLUE);
        }
    });
    frame.setLayout(new FlowLayout());
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.add(nameLabel);
    frame.add(nameField);
    frame.add(ageLabel);
    frame.add(ageField);
    frame.add(submitButton);
    frame.add(resultLabel);
    frame.setVisible(true);
    frame.setSize(300,200);
}

