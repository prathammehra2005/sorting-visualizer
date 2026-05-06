import java.awt.*;
import java.util.Random;
import javax.swing.*;
enum SortType {
    SELECTION,
    BUBBLE,
    INSERTION
}

public class SortingVisualizer extends JPanel {
    private final int WIDTH = 800, HEIGHT = 400;
    private final int BAR_WIDTH = 5;
    private final int NUM_BARS = WIDTH / BAR_WIDTH;
    private int[] array = new int[NUM_BARS];
    private SortType currentSort = SortType.SELECTION;
    private int curIndex=-1;
    private int compareIndex=-1;
    private int sortedIndex=-1;
    public SortingVisualizer() {
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        resetArray();
    }

    public void resetArray() {
        Random rng = new Random();
        for (int i = 0; i < NUM_BARS; i++) {
            array[i] = rng.nextInt(HEIGHT);
        }
        repaint();
    }

    // This runs in a separate thread to keep the UI responsive
    public void startSorting() {
        new Thread(() -> {
            switch (currentSort) {
                case BUBBLE:
                    bubbleSort();
                    break;
                case INSERTION:
                    insertionSort();
                    break;
                case SELECTION:
                default:
                    selectionSort();
            }
            JOptionPane.showMessageDialog(this, "Sorting Complete!");
        }).start();
    }
    private void bubbleSort() {
        for (int i = 0; i < array.length - 1; i++) {
            sortedIndex=array.length-i-1;
            for (int j = 0; j < array.length - i - 1; j++) {
                curIndex=j;
                compareIndex=j+1;
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
                repaint();
                sleep();
            }
        }
    }

    private void insertionSort() {
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;
            curIndex=i;
            while (j >= 0 && array[j] > key) {
                compareIndex=j;
                array[j + 1] = array[j];
                j--;
                repaint();
                sleep();
            }
            array[j + 1] = key;
            repaint();
            sleep();
            sortedIndex=i;
        }
    }

    private void selectionSort() {
    for (int i = 0; i < array.length - 1; i++) {
        int minIdx = i;
        sortedIndex = i - 1;

        for (int j = i + 1; j < array.length; j++) {
            curIndex = minIdx;
            compareIndex = j;

            if (array[j] < array[minIdx]) {
                minIdx = j;
            }

            repaint();  
            sleep();     
        }
        int temp = array[minIdx];
        array[minIdx] = array[i];
        array[i] = temp;

        repaint();   
        sleep();
    }

    sortedIndex = array.length - 1;
    curIndex = compareIndex = -1;
}

    private void sleep() {
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        g.setColor(Color.CYAN);
        for (int i = 0; i < array.length; i++) {
            if(i==curIndex){
                g.setColor(Color.red);
            }
            else if(i==compareIndex){
                g.setColor(Color.yellow);
            }
            else if(i<=sortedIndex){
                g.setColor(Color.green);
            }
            else{
                g.setColor(Color.CYAN);
            }
            g.fillRect(i * BAR_WIDTH, HEIGHT - array[i], BAR_WIDTH, array[i]);
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Java Sorting Visualizer");
        SortingVisualizer visualizer = new SortingVisualizer();

        JButton startBtn = new JButton("Start Sort");

        JComboBox<String> algoBox = new JComboBox<>(
                new String[]{"Selection Sort", "Bubble Sort", "Insertion Sort"}
        );

        algoBox.addActionListener(e -> {
            String choice = (String) algoBox.getSelectedItem();
            if (choice.equals("Bubble Sort"))
                visualizer.currentSort = SortType.BUBBLE;
            else if (choice.equals("Insertion Sort"))
                visualizer.currentSort = SortType.INSERTION;
            else
                visualizer.currentSort = SortType.SELECTION;
        });

        startBtn.addActionListener(e -> visualizer.startSorting());

        JPanel controlPanel = new JPanel();
        controlPanel.add(algoBox);
        controlPanel.add(startBtn);

        frame.setLayout(new BorderLayout());
        frame.add(visualizer, BorderLayout.CENTER);
        frame.add(controlPanel, BorderLayout.SOUTH);

        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

}