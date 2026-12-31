import {Connection,Keypair,Transaction,sendAndConfirmTransaction,clusterApiUrl} from '@solana/web3.js';
import {createMemoInstruction} from '@solana/spl-memo'; import fs from 'node:fs';
const args=process.argv.slice(2); const input=args[args.indexOf('--input')+1]||'../backend/data/anchors-input.json'; const month=args[args.indexOf('--month')+1]||'2026-12';
const data=JSON.parse(fs.readFileSync(input,'utf8')); const row=data.find((x:any)=>x.month===month); if(!row) throw new Error(`No hash for ${month}`);
const secret=process.env.ANCHOR_SECRET_KEY; if(!secret) throw new Error('Set ANCHOR_SECRET_KEY to a funded Devnet wallet JSON array');
const payer=Keypair.fromSecretKey(Uint8Array.from(JSON.parse(secret))); const connection=new Connection(process.env.SOLANA_RPC_URL||clusterApiUrl('devnet'),'confirmed');
const tx=new Transaction().add(createMemoInstruction(`distributed-traces-2026:${month}:${row.sha256}`)); const signature=await sendAndConfirmTransaction(connection,tx,[payer]);
console.log(JSON.stringify({month,sha256:row.sha256,signature,explorer:`https://explorer.solana.com/tx/${signature}?cluster=devnet`},null,2));
