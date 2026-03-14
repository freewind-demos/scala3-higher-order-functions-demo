# Scala3 高阶函数示例

## 简介

展示 Scala 3 中的高阶函数，即接受函数作为参数或返回函数的函数。

## 基本原理

高阶函数是函数式编程的核心概念。Scala 中的函数是一等公民，可以像值一样传递。

## 启动和使用

```bash
scala-cli run .
```

## 教程

### 什么是高阶函数？

高阶函数满足以下任一条件：
1. 接受一个或多个函数作为参数
2. 返回一个函数

### 常用高阶函数

**map**: 转换每个元素
```scala
List(1, 2, 3).map(_ * 2)  // List(2, 4, 6)
```

**filter**: 过滤元素
```scala
List(1, 2, 3, 4).filter(_ % 2 == 0)  // List(2, 4)
```

**reduce**: 归约为单个值
```scala
List(1, 2, 3).reduce(_ + _)  // 6
```

**fold**: 带初始值的归约
```scala
List(1, 2, 3).fold(0)(_ + _)  // 6
```

### 自定义高阶函数

```scala
def applyTwice(f: Int => Int, x: Int): Int =
  f(f(x))

applyTwice(_ + 1, 0)  // 2
```

### 函数组合

```scala
val f = (x: Int) => x + 1
val g = (x: Int) => x * 2

val h = f.andThen(g)   // 先 f 后 g: (1 + 1) * 2 = 4
val k = f.compose(g)   // 先 g 后 f: (1 * 2) + 1 = 3
```

## 关键代码详解

```scala
def applyTwice(f: Int => Int, x: Int): Int =
  f(f(x))
```
接受一个函数 f 和一个值 x，先应用 f 两次，返回最终结果。

```scala
def filterAndTransform[T](list: List[T], predicate: T => Boolean, transform: T => T): List[T] =
  list.filter(predicate).map(transform)
```
泛型高阶函数，先过滤再转换。
