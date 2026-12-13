const dateTimeInput = document.getElementById('event-datetime');

const now = new Date();
now.setMinutes(now.getMinutes() - now.getTimezoneOffset());

dateTimeInput.min = now.toISOString().slice(0, 16);