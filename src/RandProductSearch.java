import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Locale;

public class RandProductSearch extends JFrame
{
    private JTextField searchField;
    private JTextArea resultArea;
    private JButton searchButton;
    private JButton quitButton;
    private File selectedFile;

    public RandProductSearch ()
    {
        setTitle("Random Product Search");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        selectedFile = new File(System.getProperty("user.dir") + "/src/RandomProductData.dat");

        createSearchPanel();
        createResultPanel();
        createButtonPanel();

        setSize(700, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    private void createSearchPanel()
    {
        JPanel searchPanel = new JPanel(new GridLayout(1,2,10,10));
        searchField = new JTextField();
        searchPanel.add(new JLabel("Enter partial product name:"));
        searchPanel.add(searchField);

        add(searchPanel, BorderLayout.NORTH);
    }
    private void createResultPanel()
    {
        resultArea = new JTextArea();
        resultArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(resultArea);

        add(scrollPane, BorderLayout.CENTER);
    }
    private void createButtonPanel()
    {
        JPanel buttonPanel = new JPanel();

        searchButton = new JButton("Search");
        quitButton = new JButton("Quit");
        searchButton.addActionListener(e -> searchProducts());
        quitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(searchButton);
        buttonPanel.add(quitButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    private void searchProducts()
    {
        String search = searchField.getText().trim().toLowerCase();
        if(search.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "Enter part of a product name.");
            return;
        }

        resultArea.setText("");

        if(!selectedFile.exists())
        {
            JOptionPane.showMessageDialog(this, "Random product file was not found.");
            return;
        }
        boolean found = false;

        try(RandomAccessFile raf = new RandomAccessFile(selectedFile, "r"))
        {
            resultArea.append(String.format("%-8s %-35s %-75s %10s\n",
                    "ID", "Name", "Description", "Cost"));
            resultArea.append("-----------------------------------------------------------------------------------------------\n");

            while(raf.getFilePointer() < raf.length())
            {
                String name = readFixedString(raf, Product.NAME_LENGTH).trim();
                String description = readFixedString(raf, Product.DESCRIPTION_LENGTH).trim();
                String id = readFixedString(raf, Product.ID_LENGTH).trim();
                double cost = raf.readDouble();

                if(name.toLowerCase().contains(search))
                {
                    resultArea.append(String.format("%-8s %-35s %-75s %10.2f\n",
                            id, name, description, cost));
                    found = true;
                }
            }
            if (!found)
            {
                resultArea.append("\nNo matching products found.");
            }
        }
        catch(IOException e)
        {
            JOptionPane.showMessageDialog(this, "Error reading file");
            e.printStackTrace();
        }
    }
    private String readFixedString(RandomAccessFile raf, int length) throws IOException
    {
        String str = "";
        for(int i = 0; i < length; i++)
        {
            str += raf.readChar();
        }
        return str;
    }
    public static void main(String[] args)
    {
        new RandProductSearch();
    }
}
