---
marp: true
theme: lecture
paginate: true
---

# Pandas for Data Preparation

Colan Biemer

---

## What Is Wrong?

```python
import pandas as pd
import matplotlib.pyplot as plt

orders_url = "https://raw.githubusercontent.com/bi3mer/lectures/main/cs230/data/preparation/orders.csv"
df = pd.read_csv(orders_url)
print(df)
```

```
   order_id        date customer     item    size quantity  price  total
0      1001  2026-09-01  Ann Lee   coffee   small        2   3.00   6.00
1      1002  2026-09-01  Bo Chen      Tea  medium        1   2.75   2.75
2      1003  2026-09-02  Raj Rao   latte    large        1  $4.75   4.75
3      1004  2026-09-02  Ann Lee   coffee   Large       -1   3.50  -3.50
4      1005  2026-09-31  Mia Kim    cocoa   small      two   2.50   5.00
5      1006  2026-09-03  Bo Chen    latte     med        1   4.25   4.25
6      1006  2026-09-03  Bo Chen    latte     med        1   4.25   4.25
7      1006  2026-09-03  Bo Chen    latte     med        1   4.26   4.26
8      1007  2062-09-04   Tom Ng   COFFEE     NaN        2   3.25   6.50
9      1009  2026-09-04  Raj Rao      tea  medium       20   2.75   5.50
```

<div class="footnote">The slides going forward leave out <code>orders_url</code> and the two <code>import</code> lines.</div>

---

## A Lot

- [Numbers](#4): `quantity` holds `two`, and order 1004 is for `-1` drinks
- [Dates](#15): September 31 does not exist, and 2062 has not happened yet
- [Strings](#29): `Tea`, `" latte "`, and `COFFEE` add stray capitals and spaces to drink names, and one price is `$4.75`
- [Categories](#41): the sizes include `Large`, `med`, and a blank
- [Key Fields](#49): order 1006 appears three times
- [Consistency](#57): 20 teas at 2.75 each do not cost 5.50
- [Missing Rows](#62): order 1008 has no row

**Data preparation** is finding and fixing problems like these before we use a table

---

## Numbers

---

## Strings to Numbers: `to_numeric`

```python
prices = pd.Series(["3", "2.75", "4"])
numbers = pd.to_numeric(prices)

print(prices.sum())    # 32.754
print(numbers.sum())   # 9.75
```

`to_numeric` takes a Series of strings and gives back a new Series of numbers. `sum` joins strings, as `+` does, so `prices` has to become numbers before we do math with it.

---

## Columns with the Wrong Type

```python
df = pd.read_csv(orders_url)
print(df.dtypes)
```

<pre><code>order_id      int64
date            str
customer        str
item            str
size            str
<strong>quantity        str</strong>
<strong>price           str</strong>
total       float64
dtype: object</code></pre>

We expect `quantity` and `price` to hold numbers, as `total` does, but [`read_csv`](15-pandas.html#22) made them columns of strings. Each must have at least one value that is not a number. What happens if we run `to_numeric` on `quantity`?

---

## A String That Is Not a Number

```python
df = pd.read_csv(orders_url)
quantity = pd.to_numeric(df["quantity"])
```

```
ValueError: Unable to parse string 'two' at position 4
```

Which is caused by row 4:

<pre><code>order_id          1005
date        2026-09-31
customer       Mia Kim
item             cocoa
size             small
<strong>quantity           two</strong>
price             2.50
total              5.0
Name: 4, dtype: object</code></pre>

---

## Bad Values to `NaN`: `errors="coerce"`

`to_numeric` stopped at the first bad value. How many are there?

```python
df = pd.read_csv(orders_url)
df["quantity"] = pd.to_numeric(df["quantity"], errors="coerce")
print(df["quantity"].head())
```

<pre><code>0    2.0
1    1.0
2    1.0
3   -1.0
4    <strong>NaN</strong>
Name: quantity, dtype: float64</code></pre>

With the argument `errors="coerce"`, `to_numeric` sets a value it cannot read to [`NaN`](15-pandas.html#24) rather than raise a `ValueError`. The column becomes `float64`, since `NaN` is a float.

---

## Counting the Problems: `isna`

```python
df = pd.read_csv(orders_url)
df["quantity"] = pd.to_numeric(df["quantity"], errors="coerce")
print(df["quantity"].isna().sum())   # 1
```

`isna` marks each missing value `True`, and `sum` counts the `True` values. The `two` is the only quantity that `to_numeric` could not read.

---

## Seeing the Problems

<div class="cols">
<div>

```python
df = pd.read_csv(orders_url)
df["quantity"] = pd.to_numeric(
    df["quantity"], errors="coerce")
df["price"] = pd.to_numeric(
    df["price"], errors="coerce")

numbers = df[["quantity", "price", "total"]]
missing = numbers.isna().sum()
missing.plot(kind="bar", rot=0,
             ylabel="Missing values")
plt.show()
```

</div>
<div>

<img src="../images/viz-prep-missing.png" width="440">

</div>
</div>

`isna().sum()` on a table counts the missing values in each column, and the [bar chart](16-visualization.html#15) draws the counts. `quantity` has its `two`, and `price` has `$4.75`, which `to_numeric` could not read either. Every `total` is a number.

---

## Changing Matching Rows: `loc`

```python
df = pd.read_csv(orders_url)
df["quantity"] = pd.to_numeric(df["quantity"], errors="coerce")
df.loc[df["quantity"] < 1, "quantity"] = None
print(df["quantity"].head())
```

<pre><code>0    2.0
1    1.0
2    1.0
3    <strong>NaN</strong>
4    NaN
Name: quantity, dtype: float64</code></pre>

`-1` is a number, so `to_numeric` kept it, but no one orders fewer than one drink. [`loc[rows, column]`](15-pandas.html#36) sets `quantity` to missing in each row marked `True`. Two sets of brackets, `df["quantity"][...] = None`, change a copy and leave `df` alone.

---

## Dropping Rows by Column: `subset`

```python
df = pd.read_csv(orders_url)
df["quantity"] = pd.to_numeric(df["quantity"], errors="coerce")
df.loc[df["quantity"] < 1, "quantity"] = None
print(df.dropna(subset=["quantity"]))
```

```
   order_id        date customer     item    size  quantity  price  total
0      1001  2026-09-01  Ann Lee   coffee   small       2.0   3.00   6.00
1      1002  2026-09-01  Bo Chen      Tea  medium       1.0   2.75   2.75
2      1003  2026-09-02  Raj Rao   latte    large       1.0  $4.75   4.75
5      1006  2026-09-03  Bo Chen    latte     med       1.0   4.25   4.25
6      1006  2026-09-03  Bo Chen    latte     med       1.0   4.25   4.25
7      1006  2026-09-03  Bo Chen    latte     med       1.0   4.26   4.26
8      1007  2062-09-04   Tom Ng   COFFEE     NaN       2.0   3.25   6.50
9      1009  2026-09-04  Raj Rao      tea  medium      20.0   2.75   5.50
```

`subset` makes [`dropna`](15-pandas.html#61) check only the listed columns. Without it, order 1007 would go too, for its blank `size`.

---

## Problem: Drinks Sold

```python
# Read orders.csv from the web and print how many drinks were
# sold. Skip quantities that are not numbers or fall outside
# 1 to 10, since no one orders more than 10 drinks.
```

```
Drinks sold: 9.0
```

---

## Solution: Drinks Sold

```python
df = pd.read_csv(orders_url)
df["quantity"] = pd.to_numeric(df["quantity"], errors="coerce")
df = df[(df["quantity"] >= 1) & (df["quantity"] <= 10)]
print(f"Drinks sold: {df['quantity'].sum()}")
```

`NaN` fails every comparison, so `two` drops out along with `-1` and `20`. Order 1006 counts three times, which [Key Fields](#49) fixes.

---

## Dates

---

## Strings to Dates: `to_datetime`

```python
df = pd.read_csv(orders_url)
dates = pd.to_datetime(df["date"])
```

```
ValueError: day 31 must be in range 1..30 for month 9 in year 2026.
You might want to try: ...
```

`read_csv` reads dates [as strings](15-pandas.html#22). `to_datetime` turns them into dates and checks that each one exists, and order 1005's September 31 does not.

---

## Bad Dates to `NaT`

```python
df = pd.read_csv(orders_url)
df["date"] = pd.to_datetime(df["date"], errors="coerce")
print(df[["order_id", "date"]])
```

```
   order_id       date
0      1001 2026-09-01
1      1002 2026-09-01
2      1003 2026-09-02
3      1004 2026-09-02
4      1005        NaT
5      1006 2026-09-03
6      1006 2026-09-03
7      1006 2026-09-03
8      1007 2062-09-04
9      1009 2026-09-04
```

**`NaT`**, "not a time," marks a missing date, as `NaN` marks a missing number. `isna` works for both.

---

## Parts of a Date: `.dt`

```python
df = pd.read_csv(orders_url)
df["date"] = pd.to_datetime(df["date"], errors="coerce")
df["day"] = df["date"].dt.day_name()
print(df[["order_id", "date", "day"]].tail())
```

```
   order_id       date       day
5      1006 2026-09-03  Thursday
6      1006 2026-09-03  Thursday
7      1006 2026-09-03  Thursday
8      1007 2062-09-04    Monday
9      1009 2026-09-04    Friday
```

`.dt` runs a date method on every value, as [`.str`](15-pandas.html#55) runs a string method. `.dt.year`, `.dt.month`, and `.dt.day` give the parts as numbers, with no parentheses.

---

## Common `.dt` Methods

| Name                                                                                                | What it does                                 |
| --------------------------------------------------------------------------------------------------- | -------------------------------------------- |
| [`.dt.year`](https://pandas.pydata.org/docs/reference/api/pandas.Series.dt.year.html)               | Gives the year as a number                   |
| [`.dt.month`](https://pandas.pydata.org/docs/reference/api/pandas.Series.dt.month.html)             | Gives the month as a number, 1 to 12         |
| [`.dt.day`](https://pandas.pydata.org/docs/reference/api/pandas.Series.dt.day.html)                 | Gives the day of the month, 1 to 31          |
| [`.dt.day_name()`](https://pandas.pydata.org/docs/reference/api/pandas.Series.dt.day_name.html)     | Gives the name of the day, such as `Monday`  |
| [`.dt.month_name()`](https://pandas.pydata.org/docs/reference/api/pandas.Series.dt.month_name.html) | Gives the name of the month, such as `March` |
| [`.dt.dayofweek`](https://pandas.pydata.org/docs/reference/api/pandas.Series.dt.dayofweek.html)     | Gives the day of the week, Monday as 0       |
| [`.dt.quarter`](https://pandas.pydata.org/docs/reference/api/pandas.Series.dt.quarter.html)         | Gives the quarter of the year, 1 to 4        |

---

## Dates in a Range: `between`

```python
df = pd.read_csv(orders_url)
df["date"] = pd.to_datetime(df["date"], errors="coerce")
september = df["date"].between("2026-09-01", "2026-09-30")
print(df[~september])
```

```
   order_id       date customer    item   size quantity price  total
4      1005        NaT  Mia Kim   cocoa  small      two  2.50    5.0
8      1007 2062-09-04   Tom Ng  COFFEE    NaN        2  3.25    6.5
```

2062-09-04 is a real date, so `to_datetime` let it through. `between` checks a range, both ends included, and is `False` for `NaT`, so [`~`](15-pandas.html#50) finds both bad dates.

---

## Problem: What Is the Output?

```python
dates = pd.Series(["2024-02-29", "2026-02-29", "2028-02-29"])
dates = pd.to_datetime(dates, errors="coerce")

print(dates)
print(dates.isna().sum())
```

---

## Solution: What Is the Output?

```
0   2024-02-29
1          NaT
2   2028-02-29
dtype: datetime64[us]
1
```

2024 and 2028 are leap years. 2026 is not, so it has no February 29, and `coerce` gives `NaT`.

---

## Problem: Orders by Day, Part 1

How do you keep only the orders from year 2026 and month 9 in a table named `september`?

---

## Solution: Orders by Day, Part 1

```python
df = pd.read_csv(orders_url)
df["date"] = pd.to_datetime(df["date"], errors="coerce")
date = df["date"].dt
september = df[(date.year == 2026) & (date.month == 9)]
```

Order 1007's 2062-09-04 is in month 9 too, so checking the month alone would keep it. Order 1005's `NaT` has no year or month, so it fails both checks.

---

## Problem: Orders by Day, Part 2

How do you count the orders in `september` on each day of the week? Store the counts in `counts`.

---

## Solution: Orders by Day, Part 2

```python
df = pd.read_csv(orders_url)
df["date"] = pd.to_datetime(df["date"], errors="coerce")
date = df["date"].dt
september = df[(date.year == 2026) & (date.month == 9)]

counts = september["date"].dt.day_name().value_counts()
```

`day_name` gives each date's day, and [`value_counts`](15-pandas.html#69) counts each day name. Thursday's 3 counts order 1006 three times.

---

## Problem: Orders by Day, Part 3

<div class="cols">
<div>

How do you draw `counts` as a bar chart with flat day names, `Orders` up the side, and nothing named along the bottom?

</div>
<div>

<img src="../images/viz-prep-days.png" width="460">

</div>
</div>

---

## Solution: Orders by Day, Part 3

```python
counts.plot(kind="bar", rot=0, xlabel="", ylabel="Orders")
plt.show()
```

The index of `counts` gives the names along the bottom. Without `xlabel=""`, the chart names them `date`, the index's name.

---

## Strings

---

## How Many Drinks?

```python
df = pd.read_csv(orders_url)
print(df["item"].nunique())
```

```
7
```

The cafe sells four drinks: coffee, tea, latte, and cocoa. `nunique` counts the different values in a column, and it finds seven. Which three are extra?

---

## Seven Drinks

```python
df = pd.read_csv(orders_url)
print(list(df["item"].unique()))
```

```
['coffee', 'Tea', ' latte ', 'cocoa', 'latte', 'COFFEE', 'tea']
```

`unique` gives each different (aka unique) value once.

---

## Problem: `COFFEE`

`COFFEE` should be `coffee`. How can we fix it and every other drink name like it?

---

## Solution: `COFFEE`

```python
df = pd.read_csv(orders_url)
df["item"] = df["item"].str.lower()
print(list(df["item"].unique()))
```

```
['coffee', 'tea', ' latte ', 'cocoa', 'latte']
```

`Tea` becomes `tea` as well. Five names are left.

---

## Problem: `' latte '`

`' latte '` should be `latte`. How can we fix it and every other drink name like it?

---

## Solution: `' latte '`

```python
df = pd.read_csv(orders_url)
df["item"] = df["item"].str.lower().str.strip()
print(list(df["item"].unique()))
print(df["item"].nunique())
```

```
['coffee', 'tea', 'latte', 'cocoa']
4
```

Each `.str` method gives back a new Series, so a second `.str` can follow the first.

---

## Problem: `price`

```python
df = pd.read_csv(orders_url)
print(df["price"])
```

```
0     3.00
1     2.75
2    $4.75
3     3.50
4     2.50
5     4.25
6     4.25
7     4.26
8     3.25
9     2.75
Name: price, dtype: str
```

What stops `to_numeric` from turning this column into numbers? How can we fix it?

---

## Solution: `price`

```python
df = pd.read_csv(orders_url)
df["price"] = pd.to_numeric(df["price"].str.replace("$", ""))
print(df[["order_id", "price"]].head())
```

<pre><code>   order_id  price
0      1001   3.00
1      1002   2.75
<strong>2      1003   4.75</strong>
3      1004   3.50
4      1005   2.50</code></pre>

`.str.replace` swaps each `$` for nothing, as [`replace`](06-strings-and-format-strings.html#90) does on one string, so `to_numeric` can read order 1003's price.

---

## Problem: Drink Prices

```python
# Read orders.csv from the web and print the highest price
# of each drink.
```

```
        price
item
cocoa    2.50
coffee   3.50
latte    4.75
tea      2.75
```

---

## Solution: Drink Prices

```python
df = pd.read_csv(orders_url)
df["item"] = df["item"].str.lower().str.strip()
df["price"] = pd.to_numeric(df["price"].str.replace("$", ""))
print(df.pivot_table(index="item", values="price", aggfunc="max"))
```

```
        price
item
cocoa    2.50
coffee   3.50
latte    4.75
tea      2.75
```

Without `strip` and `lower`, `Tea`, `" latte "`, and `COFFEE` would each get a row of their own in the [pivot table](15-pandas.html#71).

---

## Splitting a Column: `.str.split`

```python
df = pd.read_csv(orders_url)
parts = df["customer"].str.split(" ", expand=True)
df[["first", "last"]] = parts
print(df[["customer", "first", "last"]].head())
```

```
  customer first  last
0  Ann Lee   Ann   Lee
1  Bo Chen    Bo  Chen
2  Raj Rao   Raj   Rao
3  Ann Lee   Ann   Lee
4  Mia Kim   Mia   Kim
```

`expand=True` puts each piece of the [`split`](06-strings-and-format-strings.html#86) in its own column, numbered from 0, and assigning to a list of two names adds both columns.

---

## Categories

---

## The `size` Column

```python
df = pd.read_csv(orders_url)
print(df["size"])
```

```
0     small
1    medium
2     large
3     Large
4     small
5       med
6       med
7       med
8       NaN
9    medium
Name: size, dtype: str
```

Order 1007 has no size, so `read_csv` gives it `NaN`.

---

## A Fixed Set of Values

```python
df = pd.read_csv(orders_url)
df["size"] = df["size"].astype("category")
print(df["size"].cat.categories)
```

```
Index(['Large', 'large', 'med', 'medium', 'small'], dtype='str')
```

A **category** is a column type whose values must come from a fixed list, the column's **categories**. The cafe has three sizes, but `astype("category")` builds the list from every different value and finds five. How can we turn `Large` into `large` and `med` into `medium`?

---

## `replace` and `lower`

```python
df = pd.read_csv(orders_url)
df["size"] = df["size"].str.lower().replace("med", "medium")
df["size"] = df["size"].astype("category")
print(df["size"].cat.categories)
```

```
Index(['large', 'medium', 'small'], dtype='str')
```

---

## Choosing the Categories: `CategoricalDtype`

```python
df = pd.read_csv(orders_url)
df["size"] = df["size"].str.lower().replace("med", "medium")

sizes = pd.CategoricalDtype(["small", "medium", "large"])
df["size"] = df["size"].astype(sizes)
print(list(df["size"].unique()))
```

```
['small', 'medium', 'large', nan]
```

`CategoricalDtype` sets the categories before we look at the data, so the column can hold only `small`, `medium`, and `large`. `astype("category")` instead takes whatever values the data has, typos included.

---

## Comparing Categories

```python
df = pd.read_csv(orders_url)
df["size"] = df["size"].str.lower().replace("med", "medium")
sizes = pd.CategoricalDtype(["small", "medium", "large"], ordered=True)
df["size"] = df["size"].astype(sizes)

big = df[df["size"] >= "medium"]
print(list(big["size"].unique()))
```

```
['medium', 'large']
```

`ordered=True` allows for comparison of values by their place in the list.

---

## Filling Missing Values: `fillna`

```python
df = pd.read_csv(orders_url)
df["size"] = df["size"].str.lower().replace("med", "medium")
sizes = pd.CategoricalDtype(["small", "medium", "large"], ordered=True)
df["size"] = df["size"].astype(sizes).fillna("medium")
print(df["size"].value_counts())
```

```
size
medium    6
small     2
large     2
Name: count, dtype: int64
```

Say we want every missing size to be `medium`. `fillna` puts one value in place of every `NaN`, and in a category column that value must be one of the categories, or pandas raises a `TypeError`.

---

## Charts in Category Order

<div class="cols">
<div>

```python
df = pd.read_csv(orders_url)
df["size"] = df["size"].str.lower()
df["size"] = df["size"].replace("med", "medium")
sizes = pd.CategoricalDtype(
    ["small", "medium", "large"], ordered=True)
df["size"] = df["size"].astype(sizes).fillna("medium")

counts = df["size"].value_counts().sort_index()
counts.plot(kind="bar", rot=0)
plt.show()
```

</div>
<div>

<img src="../images/viz-prep-sizes.png" width="420">

</div>
</div>

`value_counts` puts the most common size first. [`sort_index`](15-pandas.html#41) sorts by label, and category labels sort in the list's order, so the bars go from small to large.

---

## Key Fields

---

## Dropping Repeated Rows: `drop_duplicates`

```python
df = pd.read_csv(orders_url)
df = df.drop_duplicates()
print(df[df["order_id"] == 1006])
```

```
   order_id        date customer   item size quantity price  total
5      1006  2026-09-03  Bo Chen  latte  med        1  4.25   4.25
7      1006  2026-09-03  Bo Chen  latte  med        1  4.26   4.26
```

`drop_duplicates` drops each row that matches an earlier row in every column, so row 6, an exact copy of row 5, is gone. Row 7 differs only in price, so it stays, and order 1006 still has two rows.

---

## What Is a Key Field?

```python
df = pd.read_csv(orders_url)
df = df.drop_duplicates()
print(df["order_id"].is_unique)   # False
print(df["order_id"].nunique())   # 8
print(len(df))                    # 9
```

A **key field** is a column where `is_unique` is `True`. This means that there are no repeated values. `order_id` is not a key field, but it should be.

---

## Finding Repeated Keys: `duplicated`

```python
df = pd.read_csv(orders_url)
df = df.drop_duplicates()
print(df[df["order_id"].duplicated(keep=False)])
```

```
   order_id        date customer   item size quantity price  total
5      1006  2026-09-03  Bo Chen  latte  med        1  4.25   4.25
7      1006  2026-09-03  Bo Chen  latte  med        1  4.26   4.26
```

`duplicated` marks each row whose value appeared in an earlier row. `keep=False` marks every copy, so both 1006 rows show.

---

## Dropping by Key: `subset`

```python
df = pd.read_csv(orders_url)
df = df.drop_duplicates(subset="order_id")
print(len(df))                    # 8
print(df["order_id"].is_unique)   # True
```

With [`subset`](#12), `drop_duplicates` compares only `order_id` and keeps the first row with each id, so the 4.26 row goes. Check which row is right before dropping, since `drop_duplicates` keeps the first one without looking.

---

## A Key as the Index

```python
df = pd.read_csv(orders_url)
df = df.drop_duplicates(subset="order_id").set_index("order_id")
print(df.loc[1006])
```

```
date        2026-09-03
customer       Bo Chen
item             latte
size               med
quantity             1
price             4.25
total             4.25
Name: 1006, dtype: object
```

With a key field as the index, `loc` gives back one row as a Series, where [repeated labels](15-pandas.html#39) gave back a table.

---

## Problem: What Is the Output?

```python
df = pd.DataFrame({
    "order_id": [2001, 2002, 2002, 2003, 2003],
    "item": ["tea", "coffee", "coffee", "latte", "cocoa"],
})

print(df.duplicated().sum())
print(df["order_id"].duplicated().sum())
print(df.drop_duplicates()["order_id"].is_unique)
```

---

## Solution: What Is the Output?

```
1
2
False
```

Only the two 2002 rows match in every column. The 2003 rows are two different orders with one id, so `drop_duplicates` keeps both.

---

## Consistency

---

## Totals That Disagree

```python
df = pd.read_csv(orders_url)
df["quantity"] = pd.to_numeric(df["quantity"], errors="coerce")
df["price"] = pd.to_numeric(df["price"].str.replace("$", ""))

expected = (df["quantity"] * df["price"]).round(2)
print(df[df["total"] != expected])
```

```
   order_id        date customer   item    size  quantity  price  total
4      1005  2026-09-31  Mia Kim  cocoa   small       NaN   2.50    5.0
9      1009  2026-09-04  Raj Rao    tea  medium      20.0   2.75    5.5
```

`round(2)` keeps float math like `3 * 1.10`, which gives `3.3000000000000003`, from counting as a mismatch. `NaN` equals nothing, so order 1005 shows up too. Order 1004 does not, since `-1 * 3.50` is its total, so this check cannot replace the [range check](#11).

---

## Filling from Other Columns

```python
df = pd.read_csv(orders_url)
df["quantity"] = pd.to_numeric(df["quantity"], errors="coerce")
df["price"] = pd.to_numeric(df["price"].str.replace("$", ""))
df["quantity"] = df["quantity"].fillna(df["total"] / df["price"])
print(df[["order_id", "quantity", "price", "total"]].head())
```

<pre><code>   order_id  quantity  price  total
0      1001       2.0   3.00   6.00
1      1002       1.0   2.75   2.75
2      1003       1.0   4.75   4.75
3      1004      -1.0   3.50  -3.50
<strong>4      1005       2.0   2.50   5.00</strong></code></pre>

Given a Series, [`fillna`](#47) fills each missing value from the same row, so order 1005's quantity is `5.00 / 2.50`.

---

## Problem: Fix the Quantities

```python
# Read orders.csv from the web. Order 1009's total is right, and
# its quantity is a typo. For every order whose total is not
# quantity times price, set the quantity to total divided by
# price. Print each order's id, quantity, price, and total.
```

```
   order_id  quantity  price  total
0      1001       2.0   3.00   6.00
1      1002       1.0   2.75   2.75
2      1003       1.0   4.75   4.75
3      1004      -1.0   3.50  -3.50
4      1005       2.0   2.50   5.00
5      1006       1.0   4.25   4.25
6      1006       1.0   4.25   4.25
7      1006       1.0   4.26   4.26
8      1007       2.0   3.25   6.50
9      1009       2.0   2.75   5.50
```

---

## Solution: Fix the Quantities

```python
df = pd.read_csv(orders_url)
df["quantity"] = pd.to_numeric(df["quantity"], errors="coerce")
df["price"] = pd.to_numeric(df["price"].str.replace("$", ""))

wrong = (df["quantity"] * df["price"]).round(2) != df["total"]
df.loc[wrong, "quantity"] = df["total"] / df["price"]
print(df[["order_id", "quantity", "price", "total"]])
```

[`loc`](#11) changes only the rows marked in `wrong`: order 1005, whose `NaN` equals nothing, and order 1009, which sold 2 teas and which [Drinks Sold](#14) skipped as 20. Order 1004 keeps its `-1`.

---

## Missing Rows

---

## Missing Order Numbers

```python
df = pd.read_csv(orders_url)
ids = set(df["order_id"])
every = set(range(min(ids), max(ids) + 1))
print(every - ids)
```

```
{1008}
```

The register numbers orders one after another, so a number with no row is a lost order. [`-`](13-records-and-sets.html#16) keeps the values in the first set that are not in the second.

---

## Problem: Drinks Bo Chen Never Ordered

```python
# Read orders.csv from the web and print, sorted, the drinks
# that Bo Chen never ordered.
```

```
['cocoa', 'coffee']
```

---

## Solution: Drinks Bo Chen Never Ordered

```python
df = pd.read_csv(orders_url)
df["item"] = df["item"].str.lower().str.strip()
bo = df[df["customer"] == "Bo Chen"]
print(sorted(set(df["item"]) - set(bo["item"])))
```

Without `lower`, Bo's `Tea` would not match `tea`, and `tea` would land in the list.

---

## Rearranging a Table

---

## Wide and Long Tables

```python
monthly_url = "https://raw.githubusercontent.com/bi3mer/lectures/main/cs230/data/preparation/monthly.csv"
df = pd.read_csv(monthly_url)
print(df)
```

```
     item  Sep  Oct  Nov
0  coffee  410  385  442
1     tea  120  135  160
2   cocoa   40   95  180
```

The values in [`monthly.csv`](https://raw.githubusercontent.com/bi3mer/lectures/main/cs230/data/preparation/monthly.csv) are clean, but the table is **wide**: each row holds several values of one kind, drinks sold, in a column for each month. [`pivot_table` with `columns`](15-pandas.html#72) makes a wide table. A **long** table holds one value in each row, with the month in a column of its own. Later slides leave out `monthly_url`.

---

## Wide to Long: `melt`

```python
df = pd.read_csv(monthly_url)
long = df.melt(id_vars="item", var_name="month", value_name="sold")
print(long)
```

```
     item month  sold
0  coffee   Sep   410
1     tea   Sep   120
2   cocoa   Sep    40
3  coffee   Oct   385
4     tea   Oct   135
5   cocoa   Oct    95
6  coffee   Nov   442
7     tea   Nov   160
8   cocoa   Nov   180
```

`melt` keeps the `id_vars` columns and turns each other column into rows, with the column's name in `month` and its values in `sold`.

---

## Long to Wide: `pivot_table`

<div class="cols">
<div>

```python
df = pd.read_csv(monthly_url)
long = df.melt(id_vars="item", var_name="month",
               value_name="sold")
months = pd.CategoricalDtype(
    ["Sep", "Oct", "Nov"], ordered=True)
long["month"] = long["month"].astype(months)

wide = long.pivot_table(
    index="month", columns="item",
    values="sold", aggfunc="sum")
wide.plot()
plt.show()
```

</div>
<div>

<img src="../images/viz-prep-months.png" width="440">

</div>
</div>

[`pivot_table`](15-pandas.html#72) turns the long table wide again, now with a row for each month, so `plot` draws a line for each drink. The [category](#45) keeps the months in order; as strings, November would come first.

---

## Problem: Best Months

```python
# Read monthly.csv from the web and print every drink and month
# with more than 150 sold, most first.
```

```
     item month  sold
6  coffee   Nov   442
0  coffee   Sep   410
3  coffee   Oct   385
8   cocoa   Nov   180
7     tea   Nov   160
```

---

## Solution: Best Months

```python
df = pd.read_csv(monthly_url)
long = df.melt(id_vars="item", var_name="month", value_name="sold")
best = long[long["sold"] > 150]
print(best.sort_values("sold", ascending=False))
```

In the wide table, this takes a condition for each month column, and a row could not say which month matched.

---

## Next Up: Final Projects

TBA

<!--The pandas guides cover each topic in depth: [missing data](https://pandas.pydata.org/docs/user_guide/missing_data.html), [strings](https://pandas.pydata.org/docs/user_guide/text.html), [dates](https://pandas.pydata.org/docs/user_guide/timeseries.html), [categories](https://pandas.pydata.org/docs/user_guide/categorical.html), and [reshaping](https://pandas.pydata.org/docs/user_guide/reshaping.html).-->
