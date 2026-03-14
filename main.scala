// Scala 3 高阶函数示例
@main
def main(): Unit =
  // 高阶函数：接受函数作为参数
  val nums = List(1, 2, 3, 4, 5)

  // map: 转换每个元素
  val doubled = nums.map(_ * 2)
  println(s"翻倍: $doubled")

  // filter: 过滤元素
  val evens = nums.filter(_ % 2 == 0)
  println(s"偶数: $evens")

  // reduce: 归约元素
  val sum = nums.reduce(_ + _)
  println(s"总和: $sum")

  // fold: 带初始值的归约
  val product = nums.fold(1)(_ * _)
  println(s"乘积: $product")

  // 高阶函数示例：自定义
  def applyTwice(f: Int => Int, x: Int): Int =
    f(f(x))

  val result = applyTwice(_ + 1, 0)
  println(s"应用两次 +1: $result")

  // 函数作为返回值
  def multiplier(factor: Int): Int => Int =
    (x: Int) => x * factor

  val times3 = multiplier(3)
  println(s"3 * 4 = ${times3(4)}")

  // 组合函数
  val f = (x: Int) => x + 1
  val g = (x: Int) => x * 2
  val h = f.andThen(g)  // 先 f 后 g
  println(s"(1 + 1) * 2 = ${h(1)}")

  // 使用 compose
  val k = f.compose(g)  // 先 g 后 f
  println(s"(1 * 2) + 1 = ${k(1)}")

// 更复杂的高阶函数
def filterAndTransform[T](
  list: List[T],
  predicate: T => Boolean,
  transform: T => T
): List[T] =
  list.filter(predicate).map(transform)

@main
def advancedDemo(): Unit =
  val numbers = List(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

  // 只处理偶数，翻倍
  val result = filterAndTransform(numbers, _ % 2 == 0, _ * 2)
  println(s"偶数翻倍: $result")
