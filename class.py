# class Student:
#     def __init__(self,name,age):
#         self.name=name
#         self.age=age
# s1=Student("Ravi",20)
# print(s1.name)
# print(s1.age)       
# we can access the values of an instance var using object
# can we access class variable using object?
# can we access a class variable through a class name?
# can we access a instance variable using class name?
# no we cannot access it
# to modify instance attribte
# s1.age=35
# print(s1.__dict__)

import numpy as np
a=np.array([[1,3,0,5],[2,8,4,7],[-1,2,3,1]])
print(a)
print(a.size)
print(a.shape)


# we can create a numpy ndrray using the array() function
# indexing in array
# print(a[1,0,2])
