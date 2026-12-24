#### What did you predict for Warmup.java, and what did it actually print? Explain the lines that surprised you.
```
prediction : 7 5.0 -125          | Output 7 5.0 -126
Two                              | Two
Three                            | Three


I remember that when a bigger value is stored in a smaller space there is data loss, but not sure how it was calculated.
I also remeber that the sign gets reversed.
The other predictions were as expected. Switch statement did not stop after two as there was no break
7.9 when stored as int became 7 as it gets rounded down.
```
#### What is the difference between the static variable totalProducts and the instance variable name?
```Static variable is defined at the class level and can be accessed by all the objects of the same class. 
It can also be accessed without the object being created using class.staticVariable.

Instance variable is created for the oject instance and can be defined when creating a new object of the class.
```
####What does the copy constructor do, and why does changing p2.name not change p1.name?
```
Copy constructor takes the Product object as a parameter and then it sets the name,price,quantity to the values found in the product object passed. 
(copy) is appeneded to the name of the new product that it creates.

When use the copy constructor to create a new product using the product that is passed as the parameter in the copy constructor. 
p1 and p2 are 2 different products, hence when p2.name is changed p1 stays uneffected.
```
#### Why does Java force you to write (int) average when converting a double to an int, and what happens to the decimal part?
```
This is called explicit type casting, here we are forcing a double value into an int. 
The decimal part is always rounded down so if the value is 7.9 then the (int) 7.9 is 7.
```
