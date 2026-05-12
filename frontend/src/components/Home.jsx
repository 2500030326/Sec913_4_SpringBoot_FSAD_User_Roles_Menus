import React, { useEffect, useState } from "react";
import "./Home.css";

const Home = () => {

    // ================= STATES =================

    const [roleName, setRoleName] = useState("");
    const [menuName, setMenuName] = useState("");

    const [roles, setRoles] = useState([]);
    const [menus, setMenus] = useState([]);

    // TASK STATES
    const [task, setTask] = useState("");
    const [description, setDescription] = useState("");
    const [taskList, setTaskList] = useState([]);

    // USER STATES
    const [users, setUsers] = useState([]);

    // ================= USE EFFECT =================

    useEffect(() => {

        loadRoles();
        loadMenus();
        loadTasks();
        loadUsers();

    }, []);

    // ================= LOAD USERS =================

    function loadUsers() {

        fetch("http://localhost:8000/authservice/listusers")
            .then(res => res.json())
            .then(data => {

                setUsers(data);

            });
    }

    // ================= LOAD ROLES =================

    function loadRoles() {

        fetch("http://localhost:8000/authservice/roles")
            .then(res => res.json())
            .then(data => {
                setRoles(data);
            });
    }

    // ================= LOAD MENUS =================

    function loadMenus() {

        fetch("http://localhost:8000/authservice/menus")
            .then(res => res.json())
            .then(data => {
                setMenus(data);
            });
    }

    // ================= ADD ROLE =================

    function addRole() {

        fetch("http://localhost:8000/authservice/roles", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify({
                rolename: roleName
            })

        })
            .then(res => res.json())
            .then(data => {

                alert("Role Added Successfully");

                setRoleName("");

                loadRoles();
            });
    }

    // ================= ADD MENU =================

    function addMenu() {

        fetch("http://localhost:8000/authservice/menus", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify({
                menu: menuName,
                icon: "menu.png"
            })

        })
            .then(res => res.json())
            .then(data => {

                alert("Menu Added Successfully");

                setMenuName("");

                loadMenus();
            });
    }

    // ================= TASK METHODS =================

    function loadTasks() {

        fetch("http://localhost:8000/taskservice/list")
            .then(res => res.json())
            .then(data => {

                setTaskList(data);

            });
    }

    function addTask() {

        fetch("http://localhost:8000/taskservice/add", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify({
                task: task,
                description: description
            })

        })
            .then(res => res.json())
            .then(data => {

                alert("Task Added Successfully");

                setTask("");
                setDescription("");

                loadTasks();
            });
    }

    function deleteTask(id) {

        fetch(`http://localhost:8000/taskservice/delete/${id}`, {

            method: "DELETE"

        })
            .then(res => res.text())
            .then(data => {

                alert(data);

                loadTasks();
            });
    }

    // ================= LOGOUT =================

    function logout() {

        localStorage.clear();

        window.location.replace("/");
    }

    // ================= JSX =================

    return (

        <div className="home-container">

            <div className="top-bar">

                <div className="logo-area">

                    <img
                        src="/logo.png"
                        alt="logo"
                        className="logo"
                    />

                </div>

                <div className="user-area">

                    <span>
                        elango
                    </span>

                    <button
                        className="logout-btn"
                        onClick={logout}
                    >
                        ⏻
                    </button>

                </div>

            </div>

            <div className="main-layout">

                <div className="sidebar">

                    <h3>WORKSPACE</h3>

                    <div className="menu-item">
                        Dashboard
                    </div>

                    <div className="menu-item">
                        My Task
                    </div>

                    <div className="menu-item">
                        Task Manager
                    </div>

                    <div className="menu-item">
                        User Manager
                    </div>

                    <div className="menu-item">
                        My Profile
                    </div>

                    <div className="menu-item active">
                        Roles
                    </div>

                </div>

                <div className="content-area">

                    <div className="roles-top-card">

                        <div>

                            <p>ACCESS CONTROL</p>

                            <h1>Roles</h1>

                        </div>

                        <div className="stats">

                            <div className="stat-card">

                                <h2>
                                    {roles.length}
                                </h2>

                                <p>Roles</p>

                            </div>

                            <div className="stat-card">

                                <h2>
                                    {menus.length}
                                </h2>

                                <p>Menus</p>

                            </div>

                        </div>

                    </div>

                    <div className="cards-row">

                        <div className="roles-card">

                            <div className="roles-header">

                                <span>R</span>

                                <h2>Create Role</h2>

                            </div>

                            <input
                                type="text"
                                placeholder="Role name"
                                value={roleName}
                                onChange={(e) =>
                                    setRoleName(e.target.value)
                                }
                            />

                            <button onClick={addRole}>
                                Add Role
                            </button>

                        </div>

                        <div className="roles-card">

                            <div className="roles-header">

                                <span>M</span>

                                <h2>Create Menu</h2>

                            </div>

                            <input
                                type="text"
                                placeholder="Menu name"
                                value={menuName}
                                onChange={(e) =>
                                    setMenuName(e.target.value)
                                }
                            />

                            <button onClick={addMenu}>
                                Add Menu
                            </button>

                        </div>

                    </div>

                    <div className="cards-row">

                        <div className="roles-card">

                            <div className="roles-header">

                                <span>T</span>

                                <h2>Add Task</h2>

                            </div>

                            <input
                                type="text"
                                placeholder="Task Name"
                                value={task}
                                onChange={(e) =>
                                    setTask(e.target.value)
                                }
                            />

                            <textarea
                                placeholder="Description"
                                value={description}
                                onChange={(e) =>
                                    setDescription(e.target.value)
                                }
                            ></textarea>

                            <button onClick={addTask}>
                                Add Task
                            </button>

                        </div>

                    </div>

                    {/* TASK LIST */}

                    <div className="permissions-card">

                        <div className="permissions-header">

                            <p>TASKS</p>

                            <h2>Task List</h2>

                        </div>

                        <div className="task-list">

                            {
                                taskList.map((t) => (

                                    <div
                                        className="task-item"
                                        key={t.id}
                                    >

                                        <h3>{t.task}</h3>

                                        <p>{t.description}</p>

                                        <button
                                            onClick={() =>
                                                deleteTask(t.id)
                                            }
                                        >
                                            Delete
                                        </button>

                                    </div>
                                ))
                            }

                        </div>

                    </div>

                    {/* USER LIST */}

                    <div className="permissions-card">

                        <div className="permissions-header">

                            <p>USERS</p>

                            <h2>User List</h2>

                        </div>

                        <div className="task-list">

                            {
                                users.map((u,index)=>(

                                    <div
                                        className="task-item"
                                        key={index}
                                    >

                                        <h3>{u.fullname}</h3>

                                        <p>{u.email}</p>

                                        <p>{u.phone}</p>

                                        <p>Role : {u.role}</p>

                                    </div>

                                ))
                            }

                        </div>

                    </div>

                </div>

            </div>

        </div>
    );
};

export default Home;