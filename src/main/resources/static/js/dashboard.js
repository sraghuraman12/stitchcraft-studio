/**
 * StitchCraft Studio - Dashboard JavaScript
 * Handles AI agent interactions and dynamic UI updates
 */

// Check inventory with AI agent
function checkInventory() {
    showLoading('Analyzing inventory with AI...');

    fetch('/api/agents/inventory-check', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        }
    })
    .then(response => response.json())
    .then(data => {
        hideLoading();
        displayAgentResult(data);
    })
    .catch(error => {
        hideLoading();
        showError('Oops! Something went wrong: ' + error.message);
    });
}

// Run agent demo (from dashboard button)
function runAgentDemo() {
    checkInventory();
}

// Generate business report
function generateReport() {
    showLoading('Generating business report...');

    const reportParams = {
        report_type: 'full',
        start_date: getThirtyDaysAgo(),
        end_date: getTodayDate()
    };

    fetch('/api/agents/generate-report', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(reportParams)
    })
    .then(response => response.json())
    .then(data => {
        hideLoading();
        displayAgentResult(data);
    })
    .catch(error => {
        hideLoading();
        showError('Oops! Report generation failed: ' + error.message);
    });
}

// Display agent result in UI
function displayAgentResult(result) {
    const resultsDiv = document.getElementById('agentResults');
    const outputPre = document.getElementById('agentOutput');

    if (result.success) {
        // Show formatted report if available
        const displayText = result.formattedReport || result.message || JSON.stringify(result.data, null, 2);
        outputPre.textContent = displayText;

        // Add execution time if available
        if (result.executionTimeMs) {
            const timeNote = document.createElement('div');
            timeNote.className = 'text-muted mt-3';
            timeNote.innerHTML = `<small>✨ Completed in ${result.executionTimeMs}ms</small>`;
            outputPre.appendChild(timeNote);
        }

        resultsDiv.style.display = 'block';

        // Scroll to results
        resultsDiv.scrollIntoView({ behavior: 'smooth', block: 'start' });
    } else {
        showError('Agent execution failed: ' + (result.error || 'Unknown error'));
    }
}

// Show loading indicator
function showLoading(message) {
    const loadingHtml = `
        <div id="loadingOverlay" class="position-fixed top-0 start-0 w-100 h-100 d-flex align-items-center justify-content-center" style="background: rgba(255, 255, 255, 0.95); z-index: 9999;">
            <div class="text-center">
                <div class="spinner-border mb-3" role="status" style="width: 3rem; height: 3rem; color: #6366F1;">
                    <span class="visually-hidden">Loading...</span>
                </div>
                <div class="fs-5 fw-semibold" style="color: #1F2937;">${message}</div>
            </div>
        </div>
    `;
    document.body.insertAdjacentHTML('beforeend', loadingHtml);
}

// Hide loading indicator
function hideLoading() {
    const overlay = document.getElementById('loadingOverlay');
    if (overlay) {
        overlay.remove();
    }
}

// Show error message
function showError(message) {
    const errorHtml = `
        <div class="alert alert-warning alert-dismissible fade show" role="alert">
            <strong>⚠️ Oops!</strong> ${message}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    `;
    document.querySelector('.container').insertAdjacentHTML('afterbegin', errorHtml);

    // Auto-dismiss after 5 seconds
    setTimeout(() => {
        const alert = document.querySelector('.alert');
        if (alert) {
            alert.remove();
        }
    }, 5000);
}

// Utility: Get date 30 days ago in YYYY-MM-DD format
function getThirtyDaysAgo() {
    const date = new Date();
    date.setDate(date.getDate() - 30);
    return formatDate(date);
}

// Utility: Get today's date in YYYY-MM-DD format
function getTodayDate() {
    return formatDate(new Date());
}

// Utility: Format date as YYYY-MM-DD
function formatDate(date) {
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');
    return `${year}-${month}-${day}`;
}
