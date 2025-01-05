<!DOCTYPE html>
<html>
<head>
    <style>
        table {
            border-collapse: collapse;
            width: 100%;
        }
        th, td {
            border: 1px solid black;
            padding: 8px;
            text-align: left;
        }
        th:first-child {
            width: 160px;
        }
        th:nth-child(2) {
            width: 70px;
        }
        th:nth-child(3) {
            width: 450px;
        }
        h1 {
            text-align: center;
        }
    </style>
</head>
<body>
<h1>MapGIS Boot 告警信息</h1>
<table>
    <tr>
        <th>记录时间</th>
        <th>日志级别</th>
        <th>日志类</th>
        <th>日志内容</th>
    </tr>
    <#list logEntries as logEntry>
    <tr>
        <td>${logEntry.time}</td>
        <td>${logEntry.level}</td>
        <td>${logEntry.className}</td>
        <td>${logEntry.content}</td>
    </tr>
    </#list>
</table>
<p>总计: ${logEntries?size}条</p>
</body>
</html>