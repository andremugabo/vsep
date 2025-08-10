const API_BASE_URL = 'http://localhost:8080/api/umuganda'; 

let events = []; 

const tableBody = document.querySelector('#umugandaTable tbody');
const eventModal = document.getElementById('eventModal');
const eventForm = document.getElementById('eventForm');
const modalTitle = document.getElementById('modalTitle');
const eventIndexInput = document.getElementById('eventIndex');
const eventDateInput = document.getElementById('eventDate');
const eventLocationInput = document.getElementById('eventLocation');
const eventDescriptionInput = document.getElementById('eventDescription');
// const eventStatusInput = document.getElementById('eventStatus');
const cancelBtn = document.getElementById('cancelBtn');
const openCreateBtn = document.getElementById('openCreateBtn');

// Fetch all events from backend
export async function fetchEvents() {
  try {
    const response = await fetch(API_BASE_URL);
    events = await response.json();
    renderTable();
  } catch (error) {
    console.error('Error fetching events:', error);
  }
}

// Render table
export function renderTable() {
  tableBody.innerHTML = '';
  events.forEach((event) => {
    console.log(event.active)
    const tr = document.createElement('tr');
    const formattedDate = new Date(event.date).toLocaleDateString();
    tr.className = 'hover:bg-gray-50 transition';
    tr.innerHTML = `
      <td class="px-4 py-3">${formattedDate}</td>
      <td class="px-4 py-3">${event.location}</td>
      <td class="px-4 py-3">${event.description}</td>
      <td class="px-4 py-3 ${event.active ? 'text-red-600' : 'text-green-600'}">
        ${event.active ? 'Upcoming' : 'Completed'}
      </td>
      <td class="px-4 py-3 space-x-2">
        <button class="edit-btn bg-govblue text-white px-3 py-1 rounded text-xs hover:bg-blue-700" data-id="${event.id}">Edit</button>
        <button class="delete-btn bg-red-500 text-white px-3 py-1 rounded text-xs hover:bg-red-600" data-id="${event.id}">Complete</button>
        <button class="attendance-btn bg-govgreen text-white px-3 py-1 rounded text-xs hover:bg-green-700" data-id="${event.id}">Attendance</button>
      </td>
    `;
    tableBody.appendChild(tr);
  });
  

  // Add listeners after render
  document.querySelectorAll('.edit-btn').forEach(btn => {
    btn.addEventListener('click', () => openEditModal(btn.dataset.id));
  });
  document.querySelectorAll('.delete-btn').forEach(btn => {
    btn.addEventListener('click', () => deleteEvent(btn.dataset.id));
  });
  document.querySelectorAll('.attendance-btn').forEach(btn => {
    btn.addEventListener('click', () => openAttendancePage(btn.dataset.id));
  });
}

function openAttendancePage(eventId) {
  // Redirect to attendance page with event ID, adjust the path as needed
  window.location.href = `attendance.html?eventId=${eventId}`;
}
// Open edit modal
export function openEditModal(id) {
  const event = events.find(ev => ev.id == id);
  if (!event) return;

  modalTitle.textContent = 'Edit Umuganda Event';
  eventIndexInput.value = event.id;
  eventDateInput.value = event.date;
  eventLocationInput.value = event.location;
  eventDescriptionInput.value = event.description;
//   eventStatusInput.value = event.status;
  eventModal.classList.remove('hidden');
}

// Open create modal
export function openCreateModal() {
  modalTitle.textContent = 'Create New Umuganda Event';
  eventIndexInput.value = '';
  eventDateInput.value = '';
  eventLocationInput.value = '';
  eventDescriptionInput.value = '';
//   eventStatusInput.value = 'Upcoming';
  eventModal.classList.remove('hidden');
}

// Close modal
export function closeModal() {
  eventModal.classList.add('hidden');
  eventForm.reset();
}

// Delete event
export async function deleteEvent(id) {
  if (!confirm('Are you sure you want to delete this event?')) return;

  try {
    await fetch(`${API_BASE_URL}/delete/${id}`, { method: 'PUT' }); 
    await fetchEvents(); 
  } catch (error) {
    console.error('Error deleting event:', error);
  }
}

// Form handling
export function initEventForm() {
  eventForm.addEventListener('submit', async function (e) {
    e.preventDefault();

    const id = eventIndexInput.value;
    const eventData = {
      date: eventDateInput.value,
      location: eventLocationInput.value,
      description: eventDescriptionInput.value,
    //   status: eventStatusInput.value,
    };

    try {
      if (id === '') {
        // Create new event
        await fetch(`${API_BASE_URL}/create`, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(eventData),
        });
      } else {
        // Update existing event
        await fetch(`${API_BASE_URL}/update/${id}`, {
          method: 'PUT',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(eventData),
        });
      }

      await fetchEvents();
      closeModal();
    } catch (error) {
      console.error('Error saving event:', error);
    }
  });
  fetchEvents()
  cancelBtn.addEventListener('click', closeModal);
  openCreateBtn.addEventListener('click', openCreateModal);
}
