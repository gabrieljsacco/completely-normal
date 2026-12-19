Welcome to Completely-Normal!

To run this project:
    1. Open a new terminal 
    2. navigate to /completely-normal/backend
    3. if using powershell run .\mvnw.cmd spring-boot:run
        if using linux/macOS run ./mvnw spring-boot:run
    4. Navigate to 'http://localhost:8080' in your browser

In the browser:
    - Click "Add Attribute" to add an attribute to your relation
    - The attributes will display on the right hand side after they have been added
    
    - To add a dependency click "Add Dependency" 
    - Click the attribute(s) you wish to be on the left hand side of the dependency
    - Click next
    - Click the attribute(s) you with to be on the right hand side of the dependency
    - Click done
    - The dependency will be added to the dependency table

    - Hovering over the dependency in the table will highlight the attributes in the relation on the right
    - Clicking on a dependency will change it from a multivalued dependency to a functional dependency

    - Clicking submit will run the 4NF algorithm and split the relation into relations that satisfy 4NF.



