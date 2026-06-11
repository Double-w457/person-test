// 从 localStorage 读取任务数据
function loadTasks() {
  var data = localStorage.getItem('todo-tasks');
  return data ? JSON.parse(data) : [];
}

// 保存任务数据到 localStorage
function saveTasks(tasks) {
  localStorage.setItem('todo-tasks', JSON.stringify(tasks));
}

// 当前筛选条件
var currentFilter = 'all';
var tasks = loadTasks();

// DOM 元素
var taskInput = document.getElementById('taskInput');
var addBtn = document.getElementById('addBtn');
var taskList = document.getElementById('taskList');
var counter = document.getElementById('counter');
var clearBtn = document.getElementById('clearBtn');
var filterBtns = document.querySelectorAll('.filters button');

// 添加任务
function addTask(text) {
  var trimmed = text.trim();
  if (!trimmed) return;

  tasks.unshift({
    id: Date.now(),
    text: trimmed,
    completed: false,
  });

  saveTasks(tasks);
  taskInput.value = '';
  render();
}

// 切换完成状态
function toggleTask(id) {
  var task = tasks.find(function (t) { return t.id === id; });
  if (task) {
    task.completed = !task.completed;
    saveTasks(tasks);
    render();
  }
}

// 删除任务
function deleteTask(id) {
  tasks = tasks.filter(function (t) { return t.id !== id; });
  saveTasks(tasks);
  render();
}

// 清除已完成
function clearCompleted() {
  tasks = tasks.filter(function (t) { return !t.completed; });
  saveTasks(tasks);
  render();
}

// 获取筛选后的任务
function getFilteredTasks() {
  if (currentFilter === 'active') {
    return tasks.filter(function (t) { return !t.completed; });
  }
  if (currentFilter === 'completed') {
    return tasks.filter(function (t) { return t.completed; });
  }
  return tasks;
}

// 渲染页面
function render() {
  var filtered = getFilteredTasks();
  var activeCount = tasks.filter(function (t) { return !t.completed; }).length;
  var completedCount = tasks.length - activeCount;

  // 更新计数
  counter.textContent = activeCount + ' 项待完成';

  // 清空列表
  taskList.innerHTML = '';

  // 空状态
  if (filtered.length === 0) {
    taskList.innerHTML =
      '<li class="empty-state">' +
      '<span class="icon">' + (currentFilter === 'completed' ? '🎉' : '📝') + '</span>' +
      '<p>' + (currentFilter === 'completed' ? '还没有已完成的任务' : '暂无待办事项，添加一个吧') + '</p>' +
      '</li>';
  } else {
    // 渲染任务
    filtered.forEach(function (task) {
      var li = document.createElement('li');
      if (task.completed) {
        li.classList.add('completed');
      }

      // 复选框
      var checkbox = document.createElement('span');
      checkbox.classList.add('checkbox');
      if (task.completed) {
        checkbox.classList.add('checked');
      }
      checkbox.addEventListener('click', function () {
        toggleTask(task.id);
      });

      // 文字
      var textSpan = document.createElement('span');
      textSpan.classList.add('task-text');
      textSpan.textContent = task.text;

      // 删除按钮
      var delBtn = document.createElement('button');
      delBtn.classList.add('delete-btn');
      delBtn.innerHTML = '×';
      delBtn.addEventListener('click', function () {
        deleteTask(task.id);
      });

      li.appendChild(checkbox);
      li.appendChild(textSpan);
      li.appendChild(delBtn);
      taskList.appendChild(li);
    });
  }

  // 清除按钮显隐
  if (completedCount > 0) {
    clearBtn.classList.remove('hidden');
  } else {
    clearBtn.classList.add('hidden');
  }
}

// 事件绑定
addBtn.addEventListener('click', function () {
  addTask(taskInput.value);
});

taskInput.addEventListener('keydown', function (e) {
  if (e.key === 'Enter') {
    addTask(taskInput.value);
  }
});

clearBtn.addEventListener('click', function () {
  clearCompleted();
});

filterBtns.forEach(function (btn) {
  btn.addEventListener('click', function () {
    // 更新筛选按钮样式
    filterBtns.forEach(function (b) { b.classList.remove('active'); });
    btn.classList.add('active');
    // 更新筛选条件
    currentFilter = btn.getAttribute('data-filter');
    render();
  });
});

// 初始渲染
render();
