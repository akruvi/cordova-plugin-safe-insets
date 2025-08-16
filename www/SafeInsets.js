// www/SafeInsets.js
var exec = require('cordova/exec');

var safeInsets = {
    get: function(successCallback, errorCallback) {
        exec(successCallback, errorCallback, 'SafeInsets', 'get', []);
    }
};

module.exports = safeInsets;