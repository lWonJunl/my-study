// 서버 : Backend/NodeJS/14_ExpressUpdateUser.js

const url = "http://localhost:3000/users";

async function main() {
    const response = await fetch(url);

    console.log("HTTP 상태 코드: ", response.status);
    console.log("요청 성공 여부: ", response.ok);

    const data = await response.json()
    console.log("사용자 수: ", data.length);
    data.forEach(user => {
        console.log(`${user.name}, ${user.age}`);
    });

    console.log("JSON 문자열: ", JSON.stringify(data));
}

main();