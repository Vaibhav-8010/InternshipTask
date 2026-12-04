// Day 9: Advanced JavaScript practice
let students=[
{id:1,name:"Aarav Sharma",course:"Java Full Stack",marks:82},
{id:2,name:"Priya Patil",course:"Python",marks:91},
{id:3,name:"Rohan Deshmukh",course:"Web Development",marks:35},
{id:4,name:"Sneha Joshi",course:"Java Full Stack",marks:74},
{id:5,name:"Kunal More",course:"Data Science",marks:48}
];
const passingMarks=40;
let sortAscending=true;

const $=selector=>document.querySelector(selector);
const getPassedStudents=list=>list.filter(({marks})=>marks>=passingMarks);

function updateSummary(){
  $("#totalCount").textContent=students.length;
  $("#passedCount").textContent=getPassedStudents(students).length;
  const total=students.reduce((sum,{marks})=>sum+marks,0);
  $("#averageMarks").textContent=(students.length?total/students.length:0).toFixed(1);
}

// Escape user-provided text before placing it in the HTML table.
function escapeHTML(value){
  return String(value).replace(/[&<>"']/g,char=>({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"}[char]));
}
function renderStudents(list=students){
  // map() creates a row for every student object.
  $("#studentTableBody").innerHTML=list.map(({id,name,course,marks})=>{
    const passed=marks>=passingMarks;
    return `<tr><td>${escapeHTML(name)}</td><td>${escapeHTML(course)}</td><td>${marks}</td>
    <td><span class="result ${passed?"passed":"needs"}">${passed?"Passed":"Needs improvement"}</span></td>
    <td><button class="delete-btn" data-id="${id}" type="button">Remove</button></td></tr>`;
  }).join("");
  $("#emptyMessage").hidden=list.length!==0;
  updateSummary();
}
function applyFilters(){
  const term=$("#searchInput").value.trim().toLowerCase();
  const course=$("#filterCourse").value;
  const result=$("#filterResult").value;
  const filtered=students.filter(student=>{
    const nameMatch=student.name.toLowerCase().includes(term);
    const courseMatch=course==="all"||student.course===course;
    const resultMatch=result==="all"||(result==="passed"&&student.marks>=passingMarks)||(result==="needs"&&student.marks<passingMarks);
    return nameMatch&&courseMatch&&resultMatch;
  });
  renderStudents(filtered);
}

// Form submission event and DOM manipulation
$("#studentForm").addEventListener("submit",event=>{
  event.preventDefault();
  const name=$("#studentName").value.trim();
  const course=$("#studentCourse").value;
  const marks=Number($("#studentMarks").value);
  if(!name||!course||!Number.isFinite(marks)||marks<0||marks>100){
    $("#formMessage").textContent="Enter valid details and marks between 0 and 100.";return;
  }
  const newStudent={id:Date.now(),name,course,marks};
  // Spread operator creates a new array containing the added student.
  students=[...students,newStudent];
  $("#studentForm").reset();
  $("#formMessage").textContent=`${name} was added successfully.`;
  applyFilters();
});
$("#searchInput").addEventListener("input",applyFilters);
$("#filterCourse").addEventListener("change",applyFilters);
$("#filterResult").addEventListener("change",applyFilters);

// Event delegation: the table handles clicks on its Remove buttons.
$("#studentTableBody").addEventListener("click",event=>{
  if(event.target.matches(".delete-btn")){
    const id=Number(event.target.dataset.id);
    students=students.filter(({id:studentId})=>studentId!==id);
    $("#formMessage").textContent="Student record removed.";
    applyFilters();
  }
});
$("#sortButton").addEventListener("click",()=>{
  // Spread makes a copy before sorting.
  students=[...students].sort((a,b)=>sortAscending?a.name.localeCompare(b.name):b.name.localeCompare(a.name));
  sortAscending=!sortAscending;
  $("#sortButton").textContent=`Sort by Name ${sortAscending?"↑":"↓"}`;
  applyFilters();
});

// Promise example: simulates an asynchronous operation.
function loadStudentMessage(){
  return new Promise(resolve=>setTimeout(()=>resolve("Student data is ready (Promise example)."),600));
}
async function showStudentMessage(){
  const message=await loadStudentMessage();
  $("#formMessage").textContent=message;
}
showStudentMessage();

// Fetch API with async/await, JSON response handling and error handling.
async function fetchSamplePosts(){
  const status=$("#apiStatus"),results=$("#apiResults"),button=$("#loadApiButton");
  status.textContent="Loading data from the API...";
  results.innerHTML="";
  button.disabled=true;button.textContent="Loading...";
  try{
    const response=await fetch("https://jsonplaceholder.typicode.com/posts?_limit=4");
    if(!response.ok)throw new Error(`HTTP error: ${response.status}`);
    const posts=await response.json();
    // Destructuring extracts title and body from each API object.
    results.innerHTML=posts.map(({title,body})=>`<article class="api-card"><h3>${escapeHTML(title)}</h3><p>${escapeHTML(body)}</p></article>`).join("");
    status.textContent=`Successfully loaded ${posts.length} sample posts.`;
  }catch(error){
    status.textContent=`Could not load API data. Check your internet connection and try again. (${error.message})`;
  }finally{
    button.disabled=false;button.textContent="Fetch Sample Posts";
  }
}
$("#loadApiButton").addEventListener("click",fetchSamplePosts);
renderStudents();
