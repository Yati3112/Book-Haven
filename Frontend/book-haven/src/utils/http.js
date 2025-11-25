import constant from "./constant";

async function post(path, body) {

    console.log( "HelloWorld",path,body,constant.localDomain)
  try {
    const resp = await fetch(constant.localDomain + path, {
      method: "POST",
        credentials: 'include',
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(body),
    });
    return resp;
  } catch (error) {
    console.log(error);
    return null;
  }
}

export default{

    post
}

