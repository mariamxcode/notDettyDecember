let tally = new Array(13).fill(0);
for(let count = 1; count <= 36000000;count++){
	let sum = (Math.floor(Math.random()*6)+1) + (Math.floor(Math.random()*6)+1) 
	tally[sum]++;
	}
	
	console.log(tally));
	
	

