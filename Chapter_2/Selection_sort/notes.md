Exercise
---

2.1: Suppose you're building an app to keep track of your finances.  
1. Groceries
2. Movie
3. SFBC Membership

Every day, you write down everything you spent money on. At the end of the month  
you review your expenses and sum up how much you spent. So, you have lots ot  
inserts and a few reads. Should you use an array or a list?.

R: Based on the requirements, I would use a list instead of an array because the  
statement said that I will write down my expenses, so I'll be adding many things to   
list and following the best practices using a list would be fit much better here 
because it can be stored at any place in the memory while if I use an array  
I am going to keep changing it without knowing where it was stored in case this  
array was stored next to a file and I need to add another thing to my list, I am  
going to need to reallocate of this array in the storage

---

2.2: Suppose you're building an app for restaurants to take customer orders.  
Your app needs to store a list of orders. Server keep adding order to list, and  
chefs take orders off the list and make them. It's an order queue: servers add   
orders to the back of the queue, and the chef takes the first order off the queue  
and cook it.
* Would you use an array or a linked list to implement this queue?  
  (Hint: Linked list are good for inserts/deletes, and arrays are good for  
  random access. Which one are you going to be doing here?)  

R: I would choose, Linked list. Why?, the statement said Waiter place the orders in   
the back of the queue and chef take the first off the queue, there is no a random  
pick in both way, and I don't think array would be a good choose because in case of  
removing or adding a request with a more level of priority linked (A customer  
is yelling out due his food hasn't arrived yet) list would do a better 
job in this scenario.

---

2.3: Let's run a thought experiment. Suppose Facebook keeps a list of usernames.  
When someone tries to log in to facebook, a search is done for their usernames.   
If their names is in the list of usernames, they can log in. People log in to   
Facebook pretty often, so there are a lot of searches through this list of   
usernames. Suppose Facebook uses binary search to search the list. Binary search  
needs random access---you need to be able to get to the middle of the list of   
usernames instantly. Knowing this, would you implement the list as an array or  
a linked list?  

R: Using the statements as an answer. It is requesting for random access to get   
usernames data way faster through a binary tree, the best option here it is an array 
because it fills with all the requirements to do this task instead of linked list   
that needs to go though every single data to reach the last elements that it's store  
in it. 

---

2.4: People sing up for Facebook pretty often, too. Suppose you decided to use  
an array to store the list of users. What are the downsides of an array for  
inserts? In particular, suppose you're using binary search to search for logins  
What happens when you add new users to an array?  

R: To answer this question, we need to know, how arrays works?. In quick way
arrays store information in the memory based on this length. If its length is 5 it will  
be store in a place of the memory where it can fit, but it is not leaving a free space   
next to it so if we need to add new user to this array, we need to do 
a Memory Reallocation, adding more work and load to the process; We also have to insert  
the users in alphabetical order and shift every subsequent element one position to the  
right.

---

2.5: In reality, Facebook uses neither an array nor a linked list to store user  
information. Let's consider a hybrid data structure: an array of linked list.  
You have an array with 26 slots. Each slot points to a linked list. For example,  
the first slot in the array points to a linked list containing all the usernames  
starting with a. The second slot points to a linked list containing all the usernames  
starting with b, and so on.  

Suppose Adit B sings up for Facebook, and you want to add them to the list.  
You go to slot 1 in the array, go to the linked list for slot 1, and add Adit B  
at the end. Now, suppose you want to search for Zakhir H. You go to slot 26,  
Which points to a linked list of all the Z names. Then you search through that list  
to find Zakhir H.  

* Compare this hybrid data structure to array and linked list. Is it slower or faster  
  than each for searching and inserting? You don't have to give Big O run times, just  
  whether the new data structure would be faster or slower.

R: I would say it is a 50/50. Why? well, the first part of this structure it's being
well handled because you can go filter probably a 90% of the usernames only with the  
first letter of their names, but Looking for a specific name would be slower because  
you need to go through every element inside of that linked list to reach the username   
that you are currently looking for.

---


