# Portfolio Manager

## Class Design
![Screenshot 2026-05-19 154858.png](../../../../../diagrams/Screenshot%202026-05-19%20154858.png)

## Requirements

- I have this
- I'm done w this

### Optional
1. A
1. B
3. ✅
4. C


## Code 💻
### Interesting Code

```java
//Attributes---------------------------------

    private int yearBuilt;
    private int sqft;
    private int bedrooms;
    private int condition;
```

```diff 
//Attributes---------------------------------

    private int yearBuilt;
    private int sqft;
    private int bedrooms;
    private int condition;
    
+ @Override
+ public double getValue() {
+ return calculateValue(weight);
+ }
```
