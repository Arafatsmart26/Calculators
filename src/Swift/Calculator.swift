import Foundation

class Calculator {
    func add(_ a: Double, _ b: Double) -> Double {
        return a + b
    }
    
    func subtract(_ a: Double, _ b: Double) -> Double {
        return a - b
    }
    
    func multiply(_ a: Double, _ b: Double) -> Double {
        return a * b
    }
    
    func divide(_ a: Double, _ b: Double) -> Double? {
        guard b != 0 else { return nil }
        return a / b
    }
}

// Usage example
let calc = Calculator()
print("Add: \(calc.add(10, 5))")
print("Subtract: \(calc.subtract(10, 5))")
print("Multiply: \(calc.multiply(10, 5))")
if let result = calc.divide(10, 5) {
    print("Divide: \(result)")
}