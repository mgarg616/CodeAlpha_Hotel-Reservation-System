import javax.swing.*;
import java.awt.*;

public class HotelReservationSystem extends JFrame {

    private HotelManager manager;

    private JTextArea displayArea;

    private JTextField nameField;
    private JTextField roomField;

    public HotelReservationSystem() {

        manager = new HotelManager();

        setTitle("Hotel Reservation System");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JLabel title =
                new JLabel("Hotel Reservation System",
                        SwingConstants.CENTER);

        title.setFont(new Font("Arial",
                Font.BOLD,
                24));

        add(title, BorderLayout.NORTH);

        displayArea = new JTextArea();

        displayArea.setEditable(false);

        JScrollPane scrollPane =
                new JScrollPane(displayArea);

        add(scrollPane, BorderLayout.CENTER);

        JPanel panel = new JPanel();

        panel.setLayout(new GridLayout(5, 2, 10, 10));

        panel.add(new JLabel("Customer Name"));

        nameField = new JTextField();

        panel.add(nameField);

        panel.add(new JLabel("Room Number"));

        roomField = new JTextField();

        panel.add(roomField);

        JButton viewBtn =
                new JButton("View Rooms");

        JButton bookBtn =
                new JButton("Book Room");

        JButton cancelBtn =
                new JButton("Cancel Booking");

        JButton bookingBtn =
                new JButton("View Bookings");

        panel.add(viewBtn);
        panel.add(bookBtn);
        panel.add(cancelBtn);
        panel.add(bookingBtn);

        add(panel, BorderLayout.SOUTH);

        viewBtn.addActionListener(e -> viewRooms());

        bookBtn.addActionListener(e -> bookRoom());

        cancelBtn.addActionListener(e -> cancelBooking());

        bookingBtn.addActionListener(e -> viewBookings());

        setVisible(true);
    }

    private void viewRooms() {

        displayArea.setText("");

        for (Room room : manager.getRooms()) {

            displayArea.append(room + "\n");
        }
    }

    private void bookRoom() {

        String customer =
                nameField.getText();

        int roomNo;

        try {

            roomNo =
                    Integer.parseInt(roomField.getText());

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Enter valid room number");

            return;
        }

        String result =
                manager.bookRoom(customer,
                        roomNo);

        JOptionPane.showMessageDialog(this,
                result);

        viewRooms();
    }

    private void cancelBooking() {

        int roomNo;

        try {

            roomNo =
                    Integer.parseInt(roomField.getText());

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Invalid room number");

            return;
        }

        String result =
                manager.cancelBooking(roomNo);

        JOptionPane.showMessageDialog(this,
                result);

        viewRooms();
    }

    private void viewBookings() {

        displayArea.setText("");

        for (Booking booking :
                manager.getBookings()) {

            displayArea.append(
                    booking.toString() + "\n");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new HotelReservationSystem());
    }
}