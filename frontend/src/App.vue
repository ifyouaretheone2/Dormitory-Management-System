<template>
  <div class="container">
    <h1>寝室管理系统</h1>
    <p class="small">Vue3 + Spring Boot（内存数据，不使用数据库）</p>

    <section class="panel">
      <h2>寝室管理</h2>
      <div class="row">
        <input v-model="dormForm.building" placeholder="楼栋，例如 A栋" />
        <input v-model="dormForm.roomNo" placeholder="寝室号，例如 201" />
        <input v-model.number="dormForm.capacity" type="number" min="1" placeholder="容量" />
        <button @click="createDormitory">新增寝室</button>
      </div>
      <table>
        <thead>
          <tr>
            <th>ID</th>
            <th>楼栋</th>
            <th>寝室号</th>
            <th>容量</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="d in dormitories" :key="d.id">
            <td>{{ d.id }}</td>
            <td>{{ d.building }}</td>
            <td>{{ d.roomNo }}</td>
            <td>{{ d.capacity }}</td>
            <td><button class="secondary" @click="deleteDormitory(d.id)">删除</button></td>
          </tr>
        </tbody>
      </table>
    </section>

    <section class="panel">
      <h2>学生管理</h2>
      <div class="row">
        <input v-model="studentForm.name" placeholder="姓名" />
        <input v-model="studentForm.studentNo" placeholder="学号" />
        <select v-model.number="studentForm.dormitoryId">
          <option :value="null">选择寝室</option>
          <option v-for="d in dormitories" :key="d.id" :value="d.id">
            {{ d.building }}-{{ d.roomNo }}
          </option>
        </select>
        <button @click="createStudent">新增学生</button>
      </div>
      <table>
        <thead>
          <tr>
            <th>ID</th>
            <th>姓名</th>
            <th>学号</th>
            <th>寝室</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="s in students" :key="s.id">
            <td>{{ s.id }}</td>
            <td>{{ s.name }}</td>
            <td>{{ s.studentNo }}</td>
            <td>{{ dormLabel(s.dormitoryId) }}</td>
            <td><button class="secondary" @click="deleteStudent(s.id)">删除</button></td>
          </tr>
        </tbody>
      </table>
    </section>

    <section class="panel">
      <h2>报修管理</h2>
      <div class="row">
        <select v-model.number="repairForm.dormitoryId">
          <option :value="null">选择寝室</option>
          <option v-for="d in dormitories" :key="d.id" :value="d.id">
            {{ d.building }}-{{ d.roomNo }}
          </option>
        </select>
        <input v-model="repairForm.item" placeholder="报修内容" />
        <button @click="createRepair">提交报修</button>
      </div>
      <table>
        <thead>
          <tr>
            <th>ID</th>
            <th>寝室</th>
            <th>内容</th>
            <th>状态</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="r in repairs" :key="r.id">
            <td>{{ r.id }}</td>
            <td>{{ dormLabel(r.dormitoryId) }}</td>
            <td>{{ r.item }}</td>
            <td>{{ r.status }}</td>
            <td>
              <button @click="setRepairDone(r.id)">标记完成</button>
            </td>
          </tr>
        </tbody>
      </table>
    </section>

    <section class="panel">
      <h2>晚归/外出登记</h2>
      <div class="row">
        <select v-model.number="recordForm.studentId">
          <option :value="null">选择学生</option>
          <option v-for="s in students" :key="s.id" :value="s.id">
            {{ s.name }} ({{ s.studentNo }})
          </option>
        </select>
        <select v-model="recordForm.type">
          <option value="晚归">晚归</option>
          <option value="外出">外出</option>
        </select>
        <input v-model="recordForm.recordTime" type="datetime-local" placeholder="时间" />
        <input v-model="recordForm.reason" placeholder="原因" />
        <button @click="createLateOutRecord">新增登记</button>
      </div>
      <table>
        <thead>
          <tr>
            <th>ID</th>
            <th>学生</th>
            <th>类型</th>
            <th>时间</th>
            <th>原因</th>
            <th>是否销假</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="r in lateOutRecords" :key="r.id">
            <td>{{ r.id }}</td>
            <td>{{ studentLabel(r.studentId) }}</td>
            <td>{{ r.type }}</td>
            <td>{{ r.recordTime }}</td>
            <td>{{ r.reason }}</td>
            <td>{{ r.isCleared ? "已销假" : "未销假" }}</td>
            <td>
              <button v-if="!r.isCleared" @click="clearRecord(r.id)">销假</button>
              <span v-else class="text-secondary">已处理</span>
            </td>
          </tr>
        </tbody>
      </table>
    </section>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from "vue";
import { api } from "./api";

const dormitories = ref([]);
const students = ref([]);
const repairs = ref([]);
const lateOutRecords = ref([]);

const dormForm = reactive({ building: "", roomNo: "", capacity: 6 });
const studentForm = reactive({ name: "", studentNo: "", dormitoryId: null });
const repairForm = reactive({ dormitoryId: null, item: "" });
const recordForm = reactive({ studentId: null, type: "晚归", recordTime: "", reason: "" });

function dormLabel(id) {
  const dorm = dormitories.value.find((d) => d.id === id);
  return dorm ? `${dorm.building}-${dorm.roomNo}` : "未知寝室";
}

function studentLabel(id) {
  const student = students.value.find((s) => s.id === id);
  return student ? `${student.name} (${student.studentNo})` : "未知学生";
}

async function refreshAll() {
  dormitories.value = await api.listDormitories();
  students.value = await api.listStudents();
  repairs.value = await api.listRepairs();
  lateOutRecords.value = await api.listLateOutRecords();
}

async function createDormitory() {
  if (!dormForm.building || !dormForm.roomNo || !dormForm.capacity) return;
  await api.addDormitory({ ...dormForm });
  dormForm.building = "";
  dormForm.roomNo = "";
  dormForm.capacity = 6;
  await refreshAll();
}

async function deleteDormitory(id) {
  await api.deleteDormitory(id);
  await refreshAll();
}

async function createStudent() {
  if (!studentForm.name || !studentForm.studentNo || !studentForm.dormitoryId) return;
  await api.addStudent({ ...studentForm });
  studentForm.name = "";
  studentForm.studentNo = "";
  studentForm.dormitoryId = null;
  await refreshAll();
}

async function deleteStudent(id) {
  await api.deleteStudent(id);
  await refreshAll();
}

async function createRepair() {
  if (!repairForm.item || !repairForm.dormitoryId) return;
  await api.addRepair({ ...repairForm });
  repairForm.item = "";
  repairForm.dormitoryId = null;
  await refreshAll();
}

async function setRepairDone(id) {
  await api.updateRepairStatus(id, "已完成");
  await refreshAll();
}

async function createLateOutRecord() {
  if (!recordForm.studentId || !recordForm.reason || !recordForm.recordTime) return;
  await api.addLateOutRecord({ ...recordForm });
  recordForm.studentId = null;
  recordForm.type = "晚归";
  recordForm.recordTime = "";
  recordForm.reason = "";
  await refreshAll();
}

async function clearRecord(id) {
  await api.updateLateOutRecordClearStatus(id, true);
  await refreshAll();
}

onMounted(refreshAll);
</script>
