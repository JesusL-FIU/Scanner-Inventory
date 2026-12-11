import java.awt.*;
import java.sql.*;
import java.util.*;
import javax.swing.*;

public class scanner 
{

	public static void main(String[] args) 
	{
		scanner s = new scanner();
		employee e = new employee();

		s.signInDisplay(e);
		
	}
	
	//will add stock 
		public boolean updateStock(inventory info)
		{
			boolean update = false;
			String[] inventory_tables = { "food", "toys", "office_supplies", "cleaning_supplies" };
			for (int i = 0; i < inventory_tables.length; i++)
			{
				String barcode = info.getBarcode();
				int quantity = info.getItemCartQuantity();
				//int stock = info.getStock();
				
				String sql = "UPDATE " + inventory_tables[i] + " SET stock = stock + ? WHERE barcode = ?";
				
		        try
		        (
		        	Connection con = getConnection();
		        	PreparedStatement ps = con.prepareStatement(sql);
		        )
		        {
		        	ps.setInt(1, quantity);
		        	ps.setString(2, barcode);
		        	
		        	int isUpdated = ps.executeUpdate();
		        	if(isUpdated > 0)
		        	{
		        		update = true;
		        		return update;
		        	}
		        }
		        
		        catch (SQLException e)
				{
					e.printStackTrace();
					update = false;
				}
			}
			
			return update;
		}
	
	public void managerChoice()
	{
		JFrame frame = new JFrame();
		frame.setTitle("Choice");
		
		//frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
		frame.setSize(800, 600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	    //frame.setLocationRelativeTo(null);
	    frame.setResizable(true);
	    
	    frame.setLayout(new GridLayout(4, 3, 5, 5));
		
		JLabel title = new JLabel("Options");
		title.setHorizontalAlignment(SwingConstants.CENTER);
		title.setFont(new Font("Arial", Font.BOLD, 40));
		frame.add(new JLabel(""));
		frame.add(title);
		frame.add(new JLabel(""));
		
		JButton Checkout = new JButton("Checkout");
		Checkout.setHorizontalAlignment(SwingConstants.CENTER);
		Checkout.setFont(new Font("Arial", Font.BOLD, 20));
		frame.add(new JLabel(""));
		frame.add(Checkout);
		frame.add(new JLabel(""));
		
		Checkout.addActionListener(e -> 
		{
			scanner s = new scanner();
			cart c = new cart();
			s.scanDisplay(c);
			
			frame.setVisible(false);
		});
		
		
		JButton update = new JButton("Update Inventory");
		update.setHorizontalAlignment(SwingConstants.CENTER);
		update.setFont(new Font("Arial", Font.BOLD, 20));
		frame.add(new JLabel(""));
		frame.add(update);
		frame.add(new JLabel(""));
		
		update.addActionListener(e -> 
		{
			inventory i = new inventory();
			managerUpdate(i);
			
			frame.setVisible(false);
		});
		
		frame.setVisible(true);
	
	}
	
	public void managerUpdate(inventory info)
	{
		JFrame frame = new JFrame();
		frame.setTitle("Update");
		
		//frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
		frame.setSize(800, 600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	    //frame.setLocationRelativeTo(null);
	    frame.setResizable(true);
	    
	    frame.setLayout(new GridLayout(8, 3, 5, 5));
		
		JLabel title = new JLabel("Update");
		title.setHorizontalAlignment(SwingConstants.CENTER);
		title.setFont(new Font("Arial", Font.BOLD, 40));
		frame.add(new JLabel(""));
		frame.add(title);
		frame.add(new JLabel(""));
		
		
		JLabel barcodeLabel = new JLabel("Barcode");
		barcodeLabel.setHorizontalAlignment(SwingConstants.CENTER);
		barcodeLabel.setFont(new Font("Arial", Font.BOLD, 20));
		frame.add(new JLabel(""));
		frame.add(barcodeLabel);
		frame.add(new JLabel(""));
		
		JTextField barcode = new JTextField();
		frame.add(new JLabel(""));
		frame.add(barcode);
		frame.add(new JLabel(""));
			
		/*JLabel Price = new JLabel("Price");
		Price.setHorizontalAlignment(SwingConstants.CENTER);
		Price.setFont(new Font("Arial", Font.BOLD, 20));
		frame.add(new JLabel(""));
		frame.add(Price);
		frame.add(new JLabel(""));
		
		JTextField priceField = new JTextField();
		frame.add(new JLabel(""));
		frame.add(priceField);
		frame.add(new JLabel(""));*/
		
		JLabel Stock = new JLabel("Stock");
		Stock.setHorizontalAlignment(SwingConstants.CENTER);
		Stock.setFont(new Font("Arial", Font.BOLD, 20));
		frame.add(new JLabel(""));
		frame.add(Stock);
		frame.add(new JLabel(""));
		
		JTextField StockField = new JTextField();
		frame.add(new JLabel(""));
		frame.add(StockField);
		frame.add(new JLabel(""));
		
		JButton update = new JButton("Update Inventory");
		update.setHorizontalAlignment(SwingConstants.CENTER);
		update.setFont(new Font("Arial", Font.BOLD, 20));
		frame.add(new JLabel(""));
		frame.add(update);
		frame.add(new JLabel(""));
		
		update.addActionListener(e -> 
		{
			info.setBarcode(barcode.getText());
	        info.setItemCartQuantity(Integer.parseInt(StockField.getText()));
	        
	        updateStock(info);
	        
	        JOptionPane.showMessageDialog(frame, "UPDATED");
			
			
		});
		
		
		frame.setVisible(true);
	
	}
	
	//Connects to database
	public Connection getConnection() 
	{
		Connection con = null;

		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver"); // MySQL driver class
			//System.out.println("DRIVER FOUND");
		}
		
		catch (ClassNotFoundException e) 
		{
			e.printStackTrace();
			//System.out.println("NO DRIVER FOUND");
			return con;
		}
		// PUT IN YOUR DATABASE LOCATION NAME, USERNAME, and Password
		String dbURL = "jdbc:mysql://localhost:3306/inventory";
		String userName = "root";
		String password = "root";
		try {

			con = DriverManager.getConnection(dbURL, userName, password);
			//System.out.println("CONNECTION FOUND");
		} 
		
		catch (SQLException e) 
		{
			e.printStackTrace();
			//System.out.println("NO CONNECTION FOUND");
			return null;
		}

		return con;
	}
	
	
	//will update inventory when customer pays for products //update database
	public boolean updateInventory(inventory info)
	{
		boolean update = false;
		String[] inventory_tables = { "food", "toys", "office_supplies", "cleaning_supplies" };
		for (int i = 0; i < inventory_tables.length; i++)
		{
			String barcode = info.getBarcode();
			int quantity = info.getItemCartQuantity();
			//int stock = info.getStock();
			
			String sql = "UPDATE " + inventory_tables[i] + " SET stock = stock - ? WHERE stock >= ? AND barcode = ?";
			
	        try
	        (
	        	Connection con = getConnection();
	        	PreparedStatement ps = con.prepareStatement(sql);
	        )
	        {
	        	ps.setInt(1, quantity);
	        	ps.setInt(2, quantity);
	        	ps.setString(3, barcode);
	        	
	        	int isUpdated = ps.executeUpdate();
	        	if(isUpdated > 0)
	        	{
	        		update = true;
	        		return update;
	        	}
	        }
	        
	        catch (SQLException e)
			{
				e.printStackTrace();
				update = false;
			}
		}
		
		return update;
	}
	
	
	//will check if barcode is in database and gets it
	public boolean retrieveBarcode(inventory info) 
	{
		boolean retrieved = false;
		
		String barcode = info.getBarcode();
		
		String[] inventory_tables = { "food", "toys", "office_supplies", "cleaning_supplies" };

		for (int i = 0; i < inventory_tables.length; i++) 
		{
			String sql = "SELECT * FROM " + inventory_tables[i] + " WHERE barcode=?";

			try 
			(
					Connection con = getConnection(); 
					PreparedStatement ps = con.prepareStatement(sql);
			) 
			{
				ps.setString(1, barcode);
				try (ResultSet rs = ps.executeQuery()) 
				{
					if (rs.next()) 
					{
						//info.setBarcode(rs.getString("barcode"));
						info.setName(rs.getString("name"));
						info.setPrice(rs.getDouble("price"));
						info.setStock(rs.getInt("stock"));
						retrieved = true;
						
						return retrieved;

					}
				}
			}

			catch (SQLException e)
			{
				e.printStackTrace();
				retrieved = false;
			}
		}
		
		return retrieved;
	}
	
	//will check if signIn is in database and gets it
	public boolean retrieveEmployee(employee info) 
	{
		boolean success = false;
		
		String id = info.getId();
		String password = info.getPassword();
		String role = info.getRole();
			
		String sql = "SELECT * FROM employee WHERE id = ? AND password = ?";

		try 
		(
				Connection con = getConnection(); 
				PreparedStatement ps = con.prepareStatement(sql);
		) 
		{
			ps.setString(1, id);
			ps.setString(2, password);
			//ps.setString(3, role);
			
			try (ResultSet rs = ps.executeQuery()) 
			{
				if (rs.next()) 
				{
					info.setId(rs.getString("id"));
					info.setPassword(rs.getString("password"));
					info.setRole(rs.getString("role"));
					
					success = true;
					return success;

				}
			}
		}
		catch (SQLException e)
		{
			e.printStackTrace();
			success = false;
			
			return success;
		}
			return success;
	}
		
	
	//the look of the checkout system, the gui, the application, the customer interface
	public void scanDisplay(cart c)
	{
		//creates a window
		JFrame frame = new JFrame();
		frame.setTitle("Checkout");
		
		//frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
		frame.setSize(800, 600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
        //frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        
        //grid layout for title, headings, products, total, will auto auto size on how many products are scanned
        int rows = c.getCart().size() + 4;
        
		frame.setLayout(new GridLayout(rows, 3, 5, 5));
		
		JLabel title = new JLabel("Checkout");
		title.setHorizontalAlignment(SwingConstants.CENTER);
		title.setFont(new Font("Arial", Font.BOLD, 40));
		frame.add(new JLabel(""));
		frame.add(title);
		frame.add(new JLabel(""));
		
		JTextField barcode = new JTextField();
		frame.add(new JLabel(""));
		frame.add(barcode);
		frame.add(new JLabel(""));
		
		barcode.addActionListener(e ->
		{
		    String barcodeNumber = barcode.getText();

		    inventory item = new inventory();
		    item.setBarcode(barcodeNumber);

		    if (retrieveBarcode(item))
		    {
		        c.addCart(item);
		        frame.dispose();
		        scanDisplay(c);
		    }

		    barcode.setText("");
		});
		
		
		JLabel Items = new JLabel("Items");
		Items.setFont(new Font("Arial", Font.BOLD, 20));
		Items.setHorizontalAlignment(SwingConstants.CENTER);
		frame.add(Items);
		
		JLabel Quantity = new JLabel("Quantity");
		Quantity.setFont(new Font("Arial", Font.BOLD, 20));
		Quantity.setHorizontalAlignment(SwingConstants.CENTER);
		frame.add(Quantity);
		
		JLabel Price = new JLabel("Price");
		Price.setFont(new Font("Arial", Font.BOLD, 20));
		Price.setHorizontalAlignment(SwingConstants.CENTER);
		frame.add(Price);
		
		
		for(int i = 0; i < c.getCart().size(); i++)
		{
			inventory item = c.getCart().get(i);
			
			JLabel name = new JLabel(item.getName());
			JLabel quantity = new JLabel("" + item.getItemCartQuantity());
			JLabel price = new JLabel("$" + item.getPrice());
			
			name.setFont(new Font("Arial", Font.PLAIN, 20));
			quantity.setFont(new Font("Arial", Font.PLAIN, 20));
			price.setFont(new Font("Arial", Font.PLAIN, 20));
			
			name.setHorizontalAlignment(SwingConstants.CENTER);
			quantity.setHorizontalAlignment(SwingConstants.CENTER);
			price.setHorizontalAlignment(SwingConstants.CENTER);
			

	        frame.add(name);
	        frame.add(quantity);
	        frame.add(price);
			
		}
				
		JLabel total = new JLabel("Total: " + c.totalCost());
		total.setFont(new Font("Arial", Font.BOLD, 20));
		total.setHorizontalAlignment(SwingConstants.CENTER);
		frame.add(total);
		frame.add(new JLabel(""));
		
		JButton Pay = new JButton();
		Pay.setText("Pay");
		frame.add(Pay);
		Pay.addActionListener(e -> 
		{
			for (int i = 0; i < c.getCart().size(); i++)
			{
				inventory info = c.getCart().get(i);
				updateInventory(info);
			}
			JOptionPane.showMessageDialog(frame, "PAID!");
			
			frame.setVisible(false); 
		});

		
		frame.setVisible(true); 
		barcode.requestFocusInWindow();
	
	}
	
	public void signInDisplay(employee info)
	{
		JFrame frame = new JFrame();
		frame.setTitle("Sign In");
		
		//frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
		frame.setSize(800, 600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
        //frame.setLocationRelativeTo(null);
        frame.setResizable(true);
        
        frame.setLayout(new GridLayout(8, 3, 5, 5));
		
		JLabel title = new JLabel("Sign In");
		title.setHorizontalAlignment(SwingConstants.CENTER);
		title.setFont(new Font("Arial", Font.BOLD, 40));
		frame.add(new JLabel(""));
		frame.add(title);
		frame.add(new JLabel(""));
		
		JLabel id = new JLabel("Employee ID");
		id.setHorizontalAlignment(SwingConstants.CENTER);
		id.setFont(new Font("Arial", Font.BOLD, 20));
		frame.add(new JLabel(""));
		frame.add(id);
		frame.add(new JLabel(""));
		
		JTextField idText = new JTextField();
		frame.add(new JLabel(""));
		frame.add(idText);
		frame.add(new JLabel(""));
		
		JLabel password = new JLabel("Password");
		password.setHorizontalAlignment(SwingConstants.CENTER);
		password.setFont(new Font("Arial", Font.BOLD, 20));
		frame.add(new JLabel(""));
		frame.add(password);
		frame.add(new JLabel(""));
		
		JTextField passwordText = new JTextField();
		frame.add(new JLabel(""));
		frame.add(passwordText);
		frame.add(new JLabel(""));
		
		JButton login = new JButton();
		login.setText("Login");
		frame.add(new JLabel(""));
		frame.add(login);
		login.addActionListener(e -> 
		{
			info.setId(idText.getText());
			info.setPassword(passwordText.getText());
			
			if(retrieveEmployee(info))
			{
				
				if(info.getRole().equalsIgnoreCase("manager"))
			    {
			        managerChoice();
			        frame.setVisible(false);
			    }
				
				else
				{
					scanner s = new scanner();
				
					cart c = new cart();
					s.scanDisplay(c);
					frame.setVisible(false);
				}
			}
			
			else
			{
				JOptionPane.showMessageDialog(frame, "INCORRECT INFORMATION");
				idText.setText("");
				passwordText.setText("");
			}
			
		});
		
        
		frame.setVisible(true); 

	}
	
	
}

//class to create objects to access database
class inventory 
{
	private String barcode;// sql database
	private String name;// sql database
	private double price;// sql database
	private int stock;// sql database
	private int itemCartQuantity = 1; //show how much of a single thing a customer buys
	
	public int getItemCartQuantity()
	{
		return itemCartQuantity;
	}
	
	public void setItemCartQuantity(int itemCartQuantity)
	{
		this.itemCartQuantity = itemCartQuantity;
	}
	
	public String getBarcode() 
	{
		return barcode;
	}

	public void setBarcode(String barcode) 
	{
		this.barcode = barcode;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) 
	{
		this.name = name;
	}

	public double getPrice() 
	{
		return price;
	}

	public void setPrice(double price) 
	{
		this.price = price;
	}

	public int getStock() 
	{
		return stock;
	}

	public void setStock(int stock) 
	{
		this.stock = stock;
	}
}

//create a class that creates a cart to add items into it
class cart
{
	 private ArrayList<inventory> cart = new ArrayList<>();
	 
	 //array to hold items
	 public ArrayList<inventory> getCart()
	 {
		 return cart;
	 }
	 
	 //adds items to cart and checks if item is already in cart and just adds the quantity of it if another one is added
	 public void addCart(inventory item)
	 {
		 for(int i = 0; i < cart.size(); i++)
		 {
			 inventory quantity = cart.get(i);
			 
			if(quantity.getBarcode().equals(item.getBarcode()))
			{
				 quantity.setItemCartQuantity(quantity.getItemCartQuantity() + 1);
				 
				 //System.out.println(item.getName() + " quantity increased.");
				 
				 return;

			}
		 }
		 
		 cart.add(item);
		 
		 //System.out.println(item.getName() + " added to cart.");
	 }
	 
	 //displays cart. //for debugging 
	 /*public void showCart()
	 {
		 for(int i = 0; i < cart.size(); i++)
		 {
			 //inventory item = cart.get(i);
			 
			 //System.out.println("\nBarcode: " + item.getBarcode());
			 //System.out.print("\nName: " + item.getName() + " | ");
			 //System.out.print("Quantity: " + item.getItemCartQuantity() + " | ");
			 //System.out.print("Price: $" + item.getPrice());
			 //System.out.println("Stock: " + item.getStock());
		 }
		
	 }*/
	 
	 //calculates total cost of all items in cart
	 public String totalCost()
	 {
		 double total = 0;
		 double quantityTotal = 0;
		 
		 for(int i = 0; i < cart.size(); i++)
		 {
			 inventory item = cart.get(i);
			 
			 quantityTotal = item.getPrice() * item.getItemCartQuantity();
			 
			 total = total + quantityTotal;
		 }
		 
		String decimalFix = String.format("%.2f", total);
		//System.out.println("\n\nTotal: $" + total);
		return decimalFix;
	 }
}


//THIS SHOULD BE DONE LAST
//this is extra like a employee sign in to the computer with employee id and password to unlock
//to unlock scanner checkout system. Will unlock if id and password is in the database
class employee
{
	private String id;
	private String password;
	private String role;
	
	public String getRole() 
	{
		return role;
	}
	
	public void setRole(String role) 
	{
		this.role = role;
	}
	
	
	public String getId() 
	{
		return id;
	}
	
	public void setId(String id)
	{
		this.id = id;
	}
	
	public String getPassword()
	{
		return password;
	}
	
	public void setPassword(String password)
	{
		this.password = password;
	}
}
