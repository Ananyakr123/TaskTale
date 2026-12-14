import {useState,useEffect} from 'react'

import axios from 'axios'
import './Landing.css';
import { Trash2, Pencil, CircleCheck, Heart } from 'lucide-react';
const Landing =()=>{
  const [editTitle, setEditTitle] = useState("");
const [editDescription, setEditDescription] = useState("");
  const [showEditModal, setShowEditModal] = useState(false);
const [editingTaskId, setEditingTaskId] = useState(null);
    const [tasks,setTasks]= useState([]);
    const [task,setTask]= useState({});
    const [title,setTitle]=useState("");
    const [description,setDescription]=useState("");
  const API_URL="http://localhost:8080/task-tale/api/tasks";
const saveTask=async(title,description)=>{
try{

  const newTask = {
    title: title,
    description: description
};

const response = await axios.post(API_URL, newTask);

  if(response.status===201){
    alert("Task saved successfully");

 
    setTitle("");
    setDescription("");
    setTask({});
    fetchTasks();
  }
}catch (e) {
  console.log("Error:", e);
  console.log("Backend response:", e.response?.data);
  console.log("Status:", e.response?.status);

  alert(JSON.stringify(e.response?.data));
}

}
const deleteTask = async (id) => {
  try {
      await axios.delete(`${API_URL}/${id}`);
      alert("Task deleted successfully");
      fetchTasks();
  } catch (e) {
      alert(e.message);
  }
};

const updateTask = (id) => {
  const selectedTask = tasks.find((t) => t.id === id);

  setEditingTaskId(id);
  setEditTitle(selectedTask.title);
  setEditDescription(selectedTask.description);
  setShowEditModal(true);
};
    
const saveUpdatedTask = async () => {
  try {
      const updatedTask = {
          title: editTitle,
          description: editDescription
      };

      await axios.put(`${API_URL}/${editingTaskId}`, updatedTask);

      alert("Task updated successfully");

      setShowEditModal(false);
      setEditingTaskId(null);
      setEditTitle("");
      setEditDescription("");

      fetchTasks();
  } catch (e) {
      console.log("Backend response:", e.response?.data);
      alert(e.message);
  }
};
const markCompleteTask=async(id)=>{
  try{
    const response =await axios.patch(`${API_URL}/${id}/complete`);
    if(response.status===200){
      alert("task marked as complete");
      fetchTasks();
    }
  }catch(e){
    alert(e.message);
  }
}
const fetchTasks = async () => {
  try {
    const response = await axios.get(
  API_URL
    );
    setTasks(response.data);
  } catch (e) {
    alert(e.message);
  }
};

useEffect(() => {
  fetchTasks();
}, []);
    return (
        <>
        <div className="min-h-screen w-screen bg-[linear-gradient(159deg,_#AAF0D1_0%,_#FFFAC2_100%)]">
<div className="flex min-h-screen w-screen justify-end" >
<div className='w-2/6 h-fit  rounded-2xl p-1'>

<form className="task-form" onSubmit={
      (e)=>{
        e.preventDefault();
        saveTask(title,description);

      }
    }  >
      <div className='flex gap-4 text-white fontstyle'><span>Get this done</span><Heart className="heart-animation" size={50} color="#ec4899" fill="#ec4899" /></div>
    <input
        type="text"
        name="title"
        placeholder="Enter task title"
        value={title}
        onChange={(e) => setTitle(e.target.value)}
    />

    <textarea
        name="description"
        placeholder="Enter task description"
        value={description}
        onChange={(e) => setDescription(e.target.value)}
    />

    <button type="submit" >Save Task</button>
</form>
        <div className='task-list flex flex-col gap-2'>
{tasks.map((t)=>
<div  key={t.id}><span>
    <p className='font-bold text-amber-100'>{t.title}</p>
    <p className='font-light   text-amber-100 ' >{t.description}</p>
    <p className='font-mono font-medium  text-amber-100 '>{t.completed ? "Completed" : "Pending..."}</p>
    </span>
    <span className="task-actions flex gap-20 font-bold text-2xl">

  <button onClick={() => deleteTask(t.id)} title="Delete">
    <Trash2 size={19} />
  </button>

  <button onClick={() => updateTask(t.id)} title="Modify">
    <Pencil size={19} />
  </button>

  <button onClick={() => markCompleteTask(t.id)} title="Mark Complete">
    <CircleCheck size={19} />
  </button>

</span>
</div>

)}
        </div>
        
        {showEditModal && (
    <div className="modal-overlay">

        <div className="edit-modal">

            <h2>Update Task</h2>

            <input
    type="text"
    value={editTitle}
    onChange={(e) => setEditTitle(e.target.value)}
    placeholder="Task title"
/>

<textarea
    value={editDescription}
    onChange={(e) => setEditDescription(e.target.value)}
    placeholder="Task description"
/>

            <div className="modal-actions">

                <button onClick={saveUpdatedTask}>
                    Update
                </button>

                <button
                    onClick={() => {
                        setShowEditModal(false);
                        setEditingTaskId(null);
                        setTitle("");
                        setDescription("");
                    }}
                >
                    Cancel
                </button>

            </div>

        </div>
    </div>
)}

</div>

</div> </div>
        </>
    )}

export default Landing;