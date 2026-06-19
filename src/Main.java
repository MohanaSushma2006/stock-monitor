package src; 
import java.io.BufferedReader; 
import java.io.InputStreamReader; 
import java.net.HttpURLConnection; 
import java.net.URL; 
import java.util.Scanner; 
public class Main { 
    // Replace with your API key 
    static String API_KEY = "ZQQ7GSN4UMGTUBV7"; 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        while (true) { 
            System.out.println("\nSTOCK MONITOR"); 
            System.out.println("1. Check Stock"); 
            System.out.println("2. Exit"); 
            System.out.print("Choose option: "); 
            int choice = sc.nextInt(); sc.nextLine(); 
            // clear buffer 
            if (choice == 1) { 
                System.out.print("Enter Stock Symbol (e.g., IBM): "); 
                String symbol = sc.nextLine().toUpperCase(); 
                fetchStockData(symbol); } else if (choice == 2) { 
                    System.out.println("Exiting program..."); 
                    break; 
                } else {
                     System.out.println(" Invalid option. Try again."); 
                    } 
                } sc.close(); 
            } 
            public static void fetchStockData(String symbol) { 
                try {
                     // API URL 
                    String urlString = "https://www.alphavantage.co/query?function=GLOBAL_QUOTE&symbol=" + symbol + "&apikey=" + API_KEY; 
                    URL url = new URL(urlString); HttpURLConnection conn = (HttpURLConnection) url.openConnection(); 
                    conn.setRequestMethod("GET"); 
                    BufferedReader reader = new BufferedReader( new InputStreamReader(conn.getInputStream())); 
                    String line; 
                    StringBuilder response = new StringBuilder(); 
                    while ((line = reader.readLine()) != null) { 
                        response.append(line); 
                    } 
                    reader.close(); 
                    String data = response.toString(); 
                    // Extract values 
                    String price = extract(data, "\"05. price\": \"", 15); 
                    String change = extract(data, "\"10. change percent\": \"", 24); 
                    String date = extract(data, "\"07. latest trading day\": \"", 30); 
                    // Display 
                   System.out.println("\n STOCK DETAILS");
                    System.out.println("Stock: " + symbol); 
                    System.out.println("Price: " + price + " USD"); 
                    System.out.println("Change: " + change); 
                    System.out.println("Date: " + date); 
                } 
                catch (Exception e) { 
                    System.out.println(" Error fetching data."); 
                    System.out.println(" Check Internet OR API Key."); } } 
                    // Helper method to extract values 
                    public static String extract(String data, String key, int offset) { 
                        int start = data.indexOf(key) + offset; 
                        int end = data.indexOf("\"", start); 
                        if (start == -1 || end == -1) { 
                            return "N/A"; 
                        } 
                        return data.substring(start, end);
                    }
                }