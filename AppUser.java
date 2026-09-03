import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AppUser {

    private static AppUser instance;

    public static AppUser getInstance() {
        if (instance == null) instance = new AppUser();
        return instance;
    }

    private String username    = "User";
    private int    totalBudget = 0;
    private int    totalSpent  = 0;
    private int    totalSaved  = 0;
    private int    savingGoal  = 0;
    private String currency    = "BDT — Bangladeshi Taka (৳)";
    private int    resetDay    = 1;

    private ArrayList<String[]> expenses = new ArrayList<>();

    public String getUsername() 
             { return username; }
    public void setUsername(String v)  
    { username = v; }

    public int getTotalBudget()  
         { return totalBudget; }
    public void setTotalBudget(int v) 
     { totalBudget = v; }

    public int getTotalSpent()   
         { return totalSpent; }
    public int getRemaining()  
           { return totalBudget - totalSpent; }

    public int getTotalSaved()    
        { return totalSaved; }

    public void addSaving(int v)  
         { totalSaved += v; }

    public int getSavingGoal()    
        { return savingGoal; }
    public void setSavingGoal(int v) 
      { savingGoal = v; }

    public String getCurrency()     
         { return currency; }
    public void setCurrency(String v) 
     { currency = v; }

    public int getResetDay()    
          { return resetDay; }
    public void setResetDay(int v)   
      { resetDay = v; }

    public void addExpense(String category, int amount, String date, String description) {
        expenses.add(new String[]{ category, String.valueOf(amount), date, description });
        totalSpent += amount;
    }

    public ArrayList<String[]> getExpenses()
     {
         return expenses; 
     }
    public int getExpenseCount()       
        {
             return expenses.size();
        }

    public void clearAllData() {
        expenses.clear();
        totalBudget = 0;
        totalSpent  = 0;
        totalSaved  = 0;
    }

    public Map<String, Integer> getTotalCategory() {
        Map<String, Integer> map = new HashMap<>();
        for (String[] e : expenses) {
            String cat = e[0].split("—")[0].trim();
            String[] parts = cat.split(" ");
            String key = parts[parts.length - 1];
            int amt = Integer.parseInt(e[1]);
            map.put(key, map.getOrDefault(key, 0) + amt);
        }
        return map;
    }

    public String getCurrencySymbol() {
        if (currency.contains("৳")) return "৳";
        if (currency.contains("$")) return "$";
        if (currency.contains("€")) return "€";
        if (currency.contains("£")) return "£";
        if (currency.contains("₹")) return "₹";
        return "৳";
    }
}
