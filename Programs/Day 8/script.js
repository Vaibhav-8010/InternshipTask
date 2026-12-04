// Day 8 - JavaScript Fundamentals Practice

// Variables and data types
let studentName = "Amit";
const passingMarks = 40;
let studentMarks = 78;
let isPassed = studentMarks >= passingMarks;

// 1. Conditional statements
function checkNumber() {
    const input = document.getElementById("numberInput").value;
    const result = document.getElementById("numberResult");
    if (input === "") {
        result.textContent = "Please enter a number.";
        return;
    }
    const number = Number(input);
    if (number > 0) result.textContent = number + " is positive.";
    else if (number < 0) result.textContent = number + " is negative.";
    else result.textContent = "The number is zero.";
}

// 2. Function and arithmetic operators
function calculate() {
    const firstText = document.getElementById("firstNumber").value;
    const secondText = document.getElementById("secondNumber").value;
    const result = document.getElementById("calculationResult");
    const operation = document.getElementById("operation").value;

    if (firstText === "" || secondText === "") {
        result.textContent = "Please enter both numbers.";
        return;
    }
    const first = Number(firstText);
    const second = Number(secondText);
    let answer;

    if (operation === "+") answer = first + second;
    else if (operation === "-") answer = first - second;
    else if (operation === "*") answer = first * second;
    else {
        if (second === 0) {
            result.textContent = "Division by zero is not allowed.";
            return;
        }
        answer = first / second;
    }
    result.textContent = "Result: " + answer;
}

// 3. For loop
function showNumbers() {
    const limit = Number(document.getElementById("loopLimit").value);
    const result = document.getElementById("loopResult");
    if (!Number.isInteger(limit) || limit < 1 || limit > 50) {
        result.textContent = "Enter a whole number from 1 to 50.";
        return;
    }
    let output = "";
    for (let i = 1; i <= limit; i++) {
        output += i + (i < limit ? ", " : "");
    }
    result.textContent = output;
}

// 4. Arrays
let studentNames = ["Amit", "Priya", "Rahul"];

function displayNames() {
    document.getElementById("arrayResult").textContent =
        "Student names: " + studentNames.join(", ");
}

function addName() {
    const input = document.getElementById("newName");
    const name = input.value.trim();
    if (name === "") {
        document.getElementById("arrayResult").textContent = "Please enter a name.";
        return;
    }
    studentNames.push(name);
    input.value = "";
    displayNames();
}

function sortNames() {
    studentNames.sort();
    displayNames();
}

// 5. Objects
const student = {
    id: 101,
    name: "Amit Patil",
    course: "Computer Science",
    marks: 82
};

function showStudent() {
    document.getElementById("objectResult").textContent =
        "ID: " + student.id + " | Name: " + student.name +
        " | Course: " + student.course + " | Marks: " + student.marks;
}

displayNames();
