import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class RandProductMaker extends JFrame
{
    private JTextField idField;
    private JTextField nameField;
    private JTextField descriptionField;
    private JTextField costField;
    private JTextField recordCountField;

    private JButton addButton;
    private JButton quitButton;
    private int recordCount;
    private File selectedFile;

    public RandProductMaker()
    {
        setTitle("Random Product Maker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        selectedFile = new File(System.getProperty("user.dir") + "/src/RandomProductData.dat");
        recordCount = 0;

        createFormPanel();
        createButtonPanel();

        setSize(600, 300);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    private void createFormPanel()
    {
        JPanel formPanel = new JPanel(new GridLayout(5,2,10,10));
        idField = new JTextField();
        nameField = new JTextField();
        descriptionField = new JTextField();
        costField = new JTextField();
        recordCountField = new JTextField();
        recordCountField.setEditable(false);

        formPanel.add(new JLabel("Product ID (6 characters max):"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Product Name (35 characters max):"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Description (75 characters max):"));
        formPanel.add(descriptionField);

        formPanel.add(new JLabel("Cost:"));
        formPanel.add(costField);

        formPanel.add(new JLabel("Record Count:"));
        formPanel.add(recordCountField);

        add(formPanel, BorderLayout.CENTER);
    }
    private void createButtonPanel()
    {
        JPanel buttonPanel = new JPanel();
         addButton = new JButton("Add Product");
         quitButton = new JButton("Quit");
         addButton.addActionListener(e -> addProduct());
         quitButton.addActionListener(e -> System.exit(0));
         buttonPanel.add(addButton);
         buttonPanel.add(quitButton);
         add(buttonPanel, BorderLayout.SOUTH);
    }
    private void addProduct()
    {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String description = descriptionField.getText().trim();
        String costText = costField.getText().trim();

        if(id.isEmpty() || name.isEmpty() || description.isEmpty() ||costText.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "All fileds must be filled in.");
            return;
        }
        if(id.length() > Product.ID_LENGTH)
        {
            JOptionPane.showMessageDialog(this, "ID must be 6 characters or less");
            return;
        }
        if(name.length() > Product.NAME_LENGTH)
        {
            JOptionPane.showMessageDialog(this, "Name must be 35 characters or less.");
            return;
        }

        if(description.length() > Product.DESCRIPTION_LENGTH)
        {
            JOptionPane.showMessageDialog(this, "Description must be 75 characters or less.");
            return;
        }

        double cost;

        try
        {
            cost = Double.parseDouble(costText);
        }
        catch(NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this, "Cost must be a valid number.");
            return;
        }

        Product product = new Product(id, name, description, cost);

        try(RandomAccessFile raf = new RandomAccessFile(selectedFile, "rw"))
        {
            raf.seek(raf.length());

            raf.writeChars(Product.padString(product.getName(), Product.NAME_LENGTH));
            raf.writeChars(Product.padString(product.getDescription(), Product.DESCRIPTION_LENGTH));
            raf.writeChars(Product.padString(product.getID(), Product.ID_LENGTH));
            raf.writeDouble(product.getCost());

            recordCount++;
            recordCountField.setText(String.valueOf(recordCount));

            JOptionPane.showMessageDialog(this, "Product added successfully!");

            clearFields();
        }
        catch(IOException e)
        {
            JOptionPane.showMessageDialog(this, "Error writing file.");
            e.printStackTrace();
        }
    }

    private void clearFields()
    {
        idField.setText("");
        nameField.setText("");
        descriptionField.setText("");
        costField.setText("");
        idField.requestFocus();
    }

    public static void main(String[] args)
    {
        new RandProductMaker();
    }
}

