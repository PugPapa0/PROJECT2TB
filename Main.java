/********************************************
*	AUTHORS:	Travis Becker
* COLLABORATORS: N/A
*	LAST MODIFIED:	7/31/2026
********************************************/

/********************************************
*	Asset Manager
*********************************************
*	PROGRAM DESCRIPTION:
*	This program will (hopefully) allow a user to manage a collection of IT assets.
 *  Users can add assets, view assets, check assets in and out,
 *  search for assets, and view currently available assets.
*********************************************
*	ALGORITHM:
*	Start program
 *
 * Create arrays for asset names, asset tags, assigned users, and checkout status.
 *
 * Display menu options.
 *
 * Repeat until the user chooses Exit:
 *
 *     Get the user's menu choice.
 *
 *     If choice is Add Asset:
 *         Ask the user for the asset name and asset tag.
 *         Store the asset information in the arrays.
 *
 *     If choice is View All Assets:
 *         Display every asset and its current status.
 *
 *     If choice is Check Out An Asset:
 *         Ask for the asset tag.
 *         If the asset is available, assign it to a user and mark it as checked out
 *
 *     If choice is Check in an asset:
 *         Ask for the asset tag.
 *         Mark the asset as available.
 *
 *     If choice is Search for an Asset:
 *         Ask for the asset tag.
 *         Search the arrays and display the matching asset information.
 *
 *     If choice is View Available Assets:
 *         Display only assets that are not checked out.
 *
 * End program.
*********************************************
*	STATIC METHODS:
*   main(String[] args)
*********************************************/

import java.util.Scanner;

public class Main 
{
  public static void main(String[] args)
  {
    /***** DECLARATION SECTION *****/
    Scanner input = new Scanner(System.in);

    //  Arrays used to store asset info
    String[] assetNames = new String[20];
    String[] assetTags = new String[20];
    String[] assignedTo = new String[20];
    boolean[] checkedOut = new boolean[20];

    /***** INITIALIZATION SECTION *****/
    int assetCount = 0;
    int choice = 0;
    boolean running = true;

    /***** INTRO SECTION *****/
    System.out.println("====================================");
    System.out.println("        IT Asset Manager");
    System.out.println("====================================");

    /***** PROCESSING SECTION *****/
    while (running)
    {
      System.out.println();
      System.out.println("1. Add Asset");
      System.out.println("2. View Assets");
      System.out.println("3. Check Out Asset");
      System.out.println("4. Check In Asset");
      System.out.println("5. Search Asset");
      System.out.println("6. View Available Assets");
      System.out.println("7. Exit");

      System.out.print("\nEnter your choice: ");
      choice = input.nextInt();
      input.nextLine(); // Clear newline

      switch (choice)
      {
        case 1:
          if (assetCount < assetNames.length)
          {
            System.out.print("Enter asset name: ");
            assetNames[assetCount] = input.nextLine();

            System.out.print("Enter asset tag: ");
            assetTags[assetCount] = input.nextLine();

            assignedTo[assetCount] = "Available";
            checkedOut[assetCount] = false;

            assetCount++;

            System.out.println("Asset added successfully.");
          }
          else
          {
            System.out.println("Maximum number of assets reached.");
          }
          break;
        case 2:
          System.out.println("\n========== Asset List ==========");

          if (assetCount == 0)
          {
            System.out.println("No assets have been added.");
          }
          else
          {
            for (int i = 0; i < assetCount; i++)
            {
              System.out.println("\nAsset Tag: " + assetTags[i]);
              System.out.println("Asset Name: " + assetNames[i]);
              System.out.println("Assigned To: " + assignedTo[i]);

              if (checkedOut[i])
              {
                System.out.println("Status: Checked Out");
              }
              else
              {
                System.out.println("Status: Available");
              }
            }
          }

          break;
        case 3:
          System.out.print("Enter asset tag to check out: ");
          String checkoutTag = input.nextLine();

          boolean found = false;

          for (int i = 0; i < assetCount; i++)
          {
            if (assetTags[i].equalsIgnoreCase(checkoutTag))
            {
              found = true;

              if (checkedOut[i])
              {
                System.out.println("This asset is already checked out to " + assignedTo[i]);
              }
              else
              {
                System.out.print("Enter employee name: ");
                assignedTo[i] = input.nextLine();

                checkedOut[i] = true;

                System.out.println("Asset checked out successfully.");
              }
            }
          }

          if (!found)
          {
            System.out.println("Asset not found.");
          }

          break;
        case 4:
          System.out.print("Enter asset tag to check in: ");
          String checkinTag = input.nextLine();

          boolean checkedIn = false;

          for (int i = 0; i < assetCount; i++)
          {
            if (assetTags[i].equalsIgnoreCase(checkinTag))
            {
              checkedIn = true;

              if (checkedOut[i])
              {
                checkedOut[i] = false;
                assignedTo[i] = "Available";

                System.out.println("Asset checked in successfully.");
              }
              else
              {
                System.out.println("This asset is already available.");
              }
            }
          }

          if (!checkedIn)
          {
            System.out.println("Asset not found.");
          }

          break;
        case 5:
          System.out.print("Enter asset tag to search: ");
          String searchTag = input.nextLine();

          boolean assetFound = false;

          for (int i = 0; i < assetCount; i++)
          {
            if (assetTags[i].equalsIgnoreCase(searchTag))
            {
              assetFound = true;

              System.out.println("\n========== Asset Found ==========");
              System.out.println("Asset Tag: " + assetTags[i]);
              System.out.println("Asset Name: " + assetNames[i]);
              System.out.println("Assigned To: " + assignedTo[i]);

              if (checkedOut[i])
              {
                System.out.println("Status: Checked Out");
              }
              else
              {
                System.out.println("Status: Available");
              }
            }
          }

          if (!assetFound)
          {
            System.out.println("Asset not found.");
          }

          break;
        case 6:
          System.out.println("\n========== Available Assets ==========");

          boolean availableFound = false;

          for (int i = 0; i < assetCount; i++)
          {
            if (!checkedOut[i])
            {
              availableFound = true;

              System.out.println("\nAsset Tag: " + assetTags[i]);
              System.out.println("Asset Name: " + assetNames[i]);
              System.out.println("Status: Available");
            }
          }

          if (!availableFound)
          {
            System.out.println("No available assets.");
          }

          break;
        case 7:
          running = false;
          System.out.println("Exiting program...");
          break;

        default:
          System.out.println("Invalid choice.");
      }
    }

    /***** OUTPUT SECTION *****/
    System.out.println("Thank you for using the IT Asset Manager.");

    input.close();
    
  }
  /***** STATIC METHODS *****/
}
