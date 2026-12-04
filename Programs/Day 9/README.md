# Day 9 – Advanced JavaScript

## Objective
Create an interactive webpage and practise DOM manipulation, event handling, array methods, ES6 features, Promises, async/await and the Fetch API.

## Project: Student Dashboard
A simple browser-based application for adding, searching, filtering, sorting and removing sample student records.

## Files
- `index.html` – webpage structure, form, filters, table and API section.
- `style.css` – layout, colors and responsive design.
- `script.js` – DOM manipulation, events, array methods and asynchronous JavaScript.

## Features
1. Dynamically display student records.
2. Add and remove student records using events.
3. Search by name and filter by course or result.
4. Sort student names alphabetically.
5. Display total students, passed students and average marks.
6. Fetch four sample posts from a public demo API.
7. Display API loading status and handle errors.

## Concepts covered
| Concept | Example in project |
|---|---|
| DOM manipulation | `querySelector`, `textContent`, `innerHTML` |
| Event handling | `submit`, `click`, `input`, `change` |
| `map()` | Create table rows and API cards |
| `filter()` | Search, filter and remove records |
| `reduce()` | Calculate total and average marks |
| Arrow functions | Callback functions and helper functions |
| Destructuring | Read object properties in function parameters |
| Spread operator | Create updated array copies |
| Promise | `loadStudentMessage()` |
| async/await | `showStudentMessage()` and `fetchSamplePosts()` |
| Fetch API | GET request to JSONPlaceholder |
| Error handling | `try`, `catch`, `finally` |

## How to run
1. Extract the ZIP file.
2. Open the folder in VS Code.
3. Open `index.html` in a browser or use VS Code Live Server.
4. Try adding, searching, filtering, sorting and removing students.
5. Click **Fetch Sample Posts** to test the Fetch API. Internet access is required.

No framework, database or installation is required.

## Sample testing
- Add a student with marks `85`: result should be Passed.
- Add a student with marks `30`: result should be Needs improvement.
- Search `Aarav`: matching record should remain visible.
- Select `Java Full Stack`: only that course should be displayed.
- Select `Passed (40+)`: only students with 40 or more marks should be displayed.
- Click Sort by Name to change alphabetical order.
- Click Fetch Sample Posts while online to display demo API data.

## Important notes
- Student records are kept in a JavaScript array and reset after refreshing the page.
- JSONPlaceholder returns sample post data, not real student information.
- Fetch API requires an internet connection; the dashboard's other features work locally.

## Git commit
```bash
git add .
git commit -m "Completed Day 9 Advanced JavaScript"
git push origin main
```
